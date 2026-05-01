$resourceBase = "resources\com\pulsehms"   # adjust if needed

# Mapping: fxml filename => [destination folder, fully qualified controller class]
$mapping = @{
    "adminDashboard.fxml"              = @("admin",   "com.pulsehms.admin.ui.AdminDashboardUI")
    "adminManageUsers.fxml"            = @("admin",   "com.pulsehms.admin.ui.AdminManageUsersUI")
    "adminVerifyRequest.fxml"          = @("admin",   "com.pulsehms.admin.ui.AdminVerifyRequestUI")
    "dashboard.fxml"                   = @("shared",  "com.pulsehms.shared.ui.DashboardUI")
    "doctorAdmissionDischarge.fxml"    = @("doctor",  "com.pulsehms.doctor.ui.DoctorAdmissionDischargeUI")
    "doctorDashboard.fxml"             = @("doctor",  "com.pulsehms.doctor.ui.DoctorDashboardUI")
    "doctorPatientRecords.fxml"        = @("doctor",  "com.pulsehms.doctor.ui.DoctorPatientRecordsUI")
    "doctorPrescriptionGenerator.fxml" = @("doctor",  "com.pulsehms.doctor.ui.DoctorPrescriptionGeneratorUI")
    "doctorProfileSettings.fxml"       = @("doctor",  "com.pulsehms.doctor.ui.DoctorProfileSettingsUI")
    "login.fxml"                       = @("auth",    "com.pulsehms.auth.ui.AuthUI")
    "nurseDashboard.fxml"              = @("nurse",   "com.pulsehms.nurse.ui.NurseDashboardUI")
    "patientAppointment.fxml"          = @("patient", "com.pulsehms.patient.ui.PatientAppointmentUI")
    "patientRegister.fxml"             = @("patient", "com.pulsehms.patient.ui.PatientRegisterUI")
    "staffAdmissionDischarge.fxml"     = @("staff",   "com.pulsehms.staff.ui.AdmissionDischargeUI")
    "staffAssignNurse.fxml"            = @("staff",   "com.pulsehms.staff.ui.AssignNurseUI")
    "staffDashboard.fxml"              = @("staff",   "com.pulsehms.staff.ui.StaffDashboardUI")
    "staffWalkinAppointment.fxml"      = @("staff",   "com.pulsehms.staff.ui.WalkInAppointmentUI")
}

foreach ($file in $mapping.Keys) {
    $destFolder      = $mapping[$file][0]
    $controllerClass = $mapping[$file][1]

    # Look in all possible old locations
    $possibleSources = @(
        "$resourceBase\$destFolder\ui\$file",   # from previous run (wrong location)
        "$resourceBase\ui\$file",               # original flat folder
        "resources\com.pulsehms.ui\$file"       # literal dot folder name
    )

    $src = $possibleSources | Where-Object { Test-Path $_ } | Select-Object -First 1

    if (-not $src) {
        Write-Host "NOT FOUND: $file" -ForegroundColor Red
        continue
    }

    $destPath = "$resourceBase\$destFolder\$file"

    # Read and update fx:controller
    $content = Get-Content $src -Raw
    $content = $content -replace 'fx:controller="[^"]*"', "fx:controller=""$controllerClass"""

    # Create destination folder and write file
    New-Item -ItemType Directory -Path "$resourceBase\$destFolder" -Force | Out-Null
    Set-Content -Path $destPath -Value $content -NoNewline

    # Remove old file
    Remove-Item -Path $src -Force

    Write-Host "Moved: $file -> $destFolder\" -ForegroundColor Green
}

# Clean up leftover empty ui folders
Get-ChildItem -Path $resourceBase -Recurse -Directory -Filter "ui" | Where-Object {
    (Get-ChildItem $_.FullName).Count -eq 0
} | ForEach-Object {
    Remove-Item $_.FullName -Force
    Write-Host "Removed empty folder: $($_.FullName)" -ForegroundColor Yellow
}

Write-Host "`nDone! Reload from Disk in IntelliJ." -ForegroundColor Cyan