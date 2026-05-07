package com.pulsehms;

import com.pulsehms.shared.util.PasswordUtils;

public class HashGenerator {
    public static void main(String[] args) throws Exception {
        String[][] entries = {
                {"adminpass",   "admin"},
        };

        for (String[] entry : entries) {
            System.out.println(entry[1] + ": " + PasswordUtils.hash(entry[0]));
        }
    }
}