$resourceBase = "resources\com\pulsehms"
$srcBase      = "src"

# JavaFX type -> import mapping
$typeImports = @{
    "Button"        = "javafx.scene.control.Button"
    "Label"         = "javafx.scene.control.Label"
    "TextField"     = "javafx.scene.control.TextField"
    "PasswordField" = "javafx.scene.control.PasswordField"
    "ComboBox"      = "javafx.scene.control.ComboBox"
    "TableView"     = "javafx.scene.control.TableView"
    "TableColumn"   = "javafx.scene.control.TableColumn"
    "ListView"      = "javafx.scene.control.ListView"
    "TextArea"      = "javafx.scene.control.TextArea"
    "CheckBox"      = "javafx.scene.control.CheckBox"
    "RadioButton"   = "javafx.scene.control.RadioButton"
    "DatePicker"    = "javafx.scene.control.DatePicker"
    "Spinner"       = "javafx.scene.control.Spinner"
    "ProgressBar"   = "javafx.scene.control.ProgressBar"
    "ScrollPane"    = "javafx.scene.control.ScrollPane"
    "VBox"          = "javafx.scene.layout.VBox"
    "HBox"          = "javafx.scene.layout.HBox"
    "AnchorPane"    = "javafx.scene.layout.AnchorPane"
    "GridPane"      = "javafx.scene.layout.GridPane"
    "BorderPane"    = "javafx.scene.layout.BorderPane"
    "StackPane"     = "javafx.scene.layout.StackPane"
    "FlowPane"      = "javafx.scene.layout.FlowPane"
    "ImageView"     = "javafx.scene.image.ImageView"
}

# Get all FXML files
$fxmlFiles = Get-ChildItem -Path $resourceBase -Filter "*.fxml" -Recurse

foreach ($fxmlFile in $fxmlFiles) {

    # ── 1. Load XML and get fx:controller ──────────────────────────────────
    [xml]$xml = Get-Content $fxmlFile.FullName
    $fxNs = "http://javafx.com/fxml/1"
    $nsManager = New-Object System.Xml.XmlNamespaceManager($xml.NameTable)
    $nsManager.AddNamespace("fx", $fxNs)

    $controller = $xml.DocumentElement.GetAttribute("controller", $fxNs)
    if (-not $controller) {
        Write-Host "No fx:controller in: $($fxmlFile.Name)" -ForegroundColor Yellow
        continue
    }

    # ── 2. Resolve Java file path from controller class ─────────────────────
    # com.pulsehms.admin.ui.AdminDashboardUI -> src/com/pulsehms/admin/ui/AdminDashboardUI.java
    $javaFilePath = "$srcBase\" + ($controller -replace "\.", "\") + ".java"

    if (-not (Test-Path $javaFilePath)) {
        Write-Host "Java file not found: $javaFilePath" -ForegroundColor Red
        continue
    }

    # ── 3. Parse FXML for fx:id fields ─────────────────────────────────────
    $fields = [ordered]@{}
    $fxIdNodes = $xml.SelectNodes("//*[@fx:id]", $nsManager)
    foreach ($node in $fxIdNodes) {
        $fxId    = $node.GetAttribute("id", $fxNs)
        $typeName = $node.LocalName
        if ($fxId -and -not $fields.Contains($fxId)) {
            $fields[$fxId] = $typeName
        }
    }

    # ── 4. Parse FXML for onAction handlers ────────────────────────────────
    $methods = @()
    $actionNodes = $xml.SelectNodes("//*[@onAction]", $nsManager)
    foreach ($node in $actionNodes) {
        $handler = $node.GetAttribute("onAction") -replace "^#", ""
        if ($handler -and $methods -notcontains $handler) {
            $methods += $handler
        }
    }

    # ── 5. Read Java file ───────────────────────────────────────────────────
    $content = Get-Content $javaFilePath -Raw

    # ── 6. Find missing fields and methods ─────────────────────────────────
    $fieldsToAdd  = [ordered]@{}
    $importsToAdd = @()
    $methodsToAdd = @()

    foreach ($fieldName in $fields.Keys) {
        $typeName = $fields[$fieldName]
        if ($content -notmatch "private\s+$typeName\s+$fieldName") {
            $fieldsToAdd[$fieldName] = $typeName
            if ($typeImports.ContainsKey($typeName)) {
                $imp = $typeImports[$typeName]
                if ($content -notmatch [regex]::Escape("import $imp;")) {
                    $importsToAdd += $imp
                }
            }
        }
    }

    foreach ($method in $methods) {
        if ($content -notmatch "void\s+$method\s*\(") {
            $methodsToAdd += $method
        }
    }

    if ($fieldsToAdd.Count -eq 0 -and $methodsToAdd.Count -eq 0) {
        Write-Host "Up to date:   $($fxmlFile.Name)" -ForegroundColor Gray
        continue
    }

    # ── 7. Add missing imports ──────────────────────────────────────────────
    $importsToAdd = $importsToAdd | Sort-Object -Unique
    foreach ($imp in $importsToAdd) {
        # Insert before the first import line
        $content = $content -replace "(import )", "import $imp;`n`$1"
        # Deduplicate in case it already existed
        break
    }
    # Safer: insert all at once before first import block
    if ($importsToAdd.Count -gt 0) {
        $importBlock = ($importsToAdd | ForEach-Object { "import $_;`n" }) -join ""
        $content = $content -replace "(import [^\n]+\n)", "$importBlock`$1"
        # Remove any duplicate import lines introduced
        $lines = $content -split "`n"
        $seen  = @{}
        $lines = $lines | Where-Object {
            if ($_ -match "^import ") {
                if ($seen.ContainsKey($_)) { return $false }
                $seen[$_] = $true
            }
            return $true
        }
        $content = $lines -join "`n"
    }

    # Add ActionEvent import if needed
    if ($methodsToAdd.Count -gt 0 -and $content -notmatch "import javafx\.event\.ActionEvent") {
        $content = $content -replace "(import javafx\.fxml\.FXML;)", "import javafx.event.ActionEvent;`n`$1"
    }

    # ── 8. Insert missing fields ────────────────────────────────────────────
    if ($fieldsToAdd.Count -gt 0) {
        $newFields = ""
        foreach ($fieldName in $fieldsToAdd.Keys) {
            $newFields += "    @FXML private $($fieldsToAdd[$fieldName]) $fieldName;`n"
        }

        # Insert after the last existing @FXML private line
        $allFxmlMatches = [regex]::Matches($content, "@FXML private [^\n]+\n")
        if ($allFxmlMatches.Count -gt 0) {
            $last       = $allFxmlMatches[$allFxmlMatches.Count - 1]
            $insertPos  = $last.Index + $last.Length
            $content    = $content.Substring(0, $insertPos) + $newFields + $content.Substring($insertPos)
        } else {
            # No existing fields — insert after class opening brace
            $content = $content -replace "(public class [^\{]+\{)", "`$1`n$newFields"
        }
    }

    # ── 9. Insert missing methods ───────────────────────────────────────────
    if ($methodsToAdd.Count -gt 0) {
        $newMethods = ""
        foreach ($method in $methodsToAdd) {
            $newMethods += "`n    @FXML`n    void $method(ActionEvent event) {`n        System.out.println(`"$method called`");`n    }`n"
        }
        # Insert before the final closing brace of the class
        $content = $content -replace "(\n\})\s*$", "$newMethods`n}"
    }

    # ── 10. Save ────────────────────────────────────────────────────────────
    Set-Content -Path $javaFilePath -Value $content -NoNewline
    Write-Host "Updated: $($fxmlFile.Name)  [+$($fieldsToAdd.Count) fields, +$($methodsToAdd.Count) methods]" -ForegroundColor Green
}

Write-Host "`nDone! Reload from Disk in IntelliJ." -ForegroundColor Cyan