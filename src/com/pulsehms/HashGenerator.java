package com.pulsehms;

import com.pulsehms.shared.util.PasswordUtils;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class HashGenerator {
    public static void main(String[] args) throws Exception {
        String[][] entries = {

                {"admin123", "admin1"},
                {"admin123", "admin2"},
                {"admin123", "admin3"},
                {"admin123", "admin4"},
                {"admin123", "admin5"},

                {"doc123", "doctor1"},
                {"doc123", "doctor2"},
                {"doc123", "doctor3"},
                {"doc123", "doctor4"},
                {"doc123", "doctor5"},
                {"doc123", "doctor6"},
                {"doc123", "doctor7"},
                {"doc123", "doctor8"},
                {"doc123", "doctor9"},
                {"doc123", "doctor10"},

                {"nurse123", "nurse1"},
                {"nurse123", "nurse2"},
                {"nurse123", "nurse3"},
                {"nurse123", "nurse4"},
                {"nurse123", "nurse5"},
                {"nurse123", "nurse6"},
                {"nurse123", "nurse7"},
                {"nurse123", "nurse8"},
                {"nurse123", "nurse9"},
                {"nurse123", "nurse10"},

                {"patient123", "patient1"},
                {"patient123", "patient2"},
                {"patient123", "patient3"},
                {"patient123", "patient4"},
                {"patient123", "patient5"},
                {"patient123", "patient6"},
                {"patient123", "patient7"},
                {"patient123", "patient8"},
                {"patient123", "patient9"},
                {"patient123", "patient10"},
                {"patient123", "patient11"},
                {"patient123", "patient12"},
                {"patient123", "patient13"},
                {"patient123", "patient14"},
                {"patient123", "patient15"},
                {"patient123", "patient16"},
                {"patient123", "patient17"},
                {"patient123", "patient18"},
                {"patient123", "patient19"},
                {"patient123", "patient20"},

                {"staff123", "staff1"},
                {"staff123", "staff2"},
                {"staff123", "staff3"},
                {"staff123", "staff4"},
                {"staff123", "staff5"},
                {"staff123", "staff6"},
                {"staff123", "staff7"},
                {"staff123", "staff8"},
                {"staff123", "staff9"},
                {"staff123", "staff10"},
        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("seed_output.txt"))) {

            for (String[] entry : entries) {
                String line = entry[1] + ": " + PasswordUtils.hash(entry[0]);
                writer.write(line);
                writer.newLine();
            }
        }

        System.out.println("Seed data written to seed_output.txt");
    }
}