package com.smartbank.utils;

public final class Utils {

        private Utils() {}
        public static void printMessages(String... messages) {
            for (String m : messages) {
                System.out.println(m);
            }
        }
}
