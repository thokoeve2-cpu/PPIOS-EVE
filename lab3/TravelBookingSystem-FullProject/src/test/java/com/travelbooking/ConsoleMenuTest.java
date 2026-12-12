package com.travelbooking;

import com.travelbooking.cli.ConsoleMenu;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleMenuTest {

    @Test
    void displaysSystemInformationWhenOptionOneIsSelected() {
        String output = runMenu("1\n0\n");

        assertTrue(output.contains("TRAVEL BOOKING SYSTEM"));
        assertTrue(output.contains("Manage flights, hotels, passengers and bookings"));
    }

    @Test
    void displaysErrorForInvalidOption() {
        String output = runMenu("invalid\n0\n");

        assertTrue(output.contains("Invalid option. Try again."));
    }

    @Test
    void exitsWhenOptionZeroIsSelected() {
        String output = runMenu("0\n");

        assertTrue(output.contains("TRAVEL BOOKING SYSTEM"));
        assertFalse(output.contains("Invalid option. Try again."));
    }

    private String runMenu(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream capturedOutput = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(capturedOutput));

            new ConsoleMenu().run();

            return capturedOutput.toString(StandardCharsets.UTF_8);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}
