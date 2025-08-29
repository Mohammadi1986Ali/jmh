package com.ai4everyone.tutorial.jmh;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class Application {
    private static final Logger log = LoggerFactory.getLogger(Application.class);
    public static void main(String[] args) throws IOException {
        log.info("Application#main");
        org.openjdk.jmh.Main.main(args);
    }
}
