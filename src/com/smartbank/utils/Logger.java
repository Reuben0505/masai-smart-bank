package com.smartbank.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public interface Logger {
    default void logInfo(String message) {
        String formatted = Logger.format(message);
        String time = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        System.out.println("[INFO] " + time + " " + formatted);
    }

    static String format(String message) {
        return "[SmartBank-Log] " + message;
    }
}
