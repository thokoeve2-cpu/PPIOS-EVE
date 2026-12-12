package com.travelbooking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class AppTest {
    @Test
    void applicationEntryPointRuns() {
        assertDoesNotThrow(() -> App.main(new String[0]));
    }
}
