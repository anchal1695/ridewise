package com.airtribe.ridewise.util;

import java.util.UUID;

public class IdGenerator {

    private IdGenerator() {
    }

    public static String generateId() {
        return UUID.randomUUID()
                .toString()
                .substring(0, 8);
    }
}