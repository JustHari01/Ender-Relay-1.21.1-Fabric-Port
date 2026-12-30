package dev.crownsheep.ender_relay;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EnderRelay {
    public static final String MOD_ID = "ender_relay";
    public static final String MOD_NAME = "Ender Relay";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static void init() {
        LOGGER.info("{} initializing!", MOD_NAME);
    }
}
