package com.flightapp.util;

import java.time.Instant;
import java.util.UUID;

public class PnrGenerator {

    public static String generate() {
        return "PNR-" + Instant.now().toEpochMilli() + "-" +
               UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }
}
