package com.cliniccare;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class GenerateHash {
    public static void main(String[] args) {
        System.out.println(BCrypt.withDefaults().hashToString(10, "12345678".toCharArray()));
    }
}
