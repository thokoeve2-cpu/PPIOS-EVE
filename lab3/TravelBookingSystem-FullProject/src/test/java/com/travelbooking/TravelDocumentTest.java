package com.travelbooking;

import com.travelbooking.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TravelDocumentTest {

    private TravelDocument createDocument() {
        return new TravelDocument(
                " AB123456 ",
                " Belarus ",
                DocumentType.PASSPORT,
                LocalDate.of(2030, 12, 31)
        );
    }

    @Test
    void createsDocumentAndTrimsDetails() {
        TravelDocument document = createDocument();

        assertEquals("AB123456", document.getNumber());
        assertEquals(DocumentType.PASSPORT, document.getType());
    }

    @Test
    void rejectsInvalidDocumentNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> new TravelDocument(null, "Belarus", DocumentType.PASSPORT,
                        LocalDate.of(2030, 12, 31)));

        assertThrows(IllegalArgumentException.class,
                () -> new TravelDocument(" ", "Belarus", DocumentType.PASSPORT,
                        LocalDate.of(2030, 12, 31)));
    }

    @Test
    void rejectsInvalidCountry() {
        assertThrows(IllegalArgumentException.class,
                () -> new TravelDocument("AB123", null, DocumentType.PASSPORT,
                        LocalDate.of(2030, 12, 31)));

        assertThrows(IllegalArgumentException.class,
                () -> new TravelDocument("AB123", " ", DocumentType.PASSPORT,
                        LocalDate.of(2030, 12, 31)));
    }

    @Test
    void rejectsNullDocumentType() {
        assertThrows(NullPointerException.class,
                () -> new TravelDocument("AB123", "Belarus", null,
                        LocalDate.of(2030, 12, 31)));
    }

    @Test
    void rejectsNullExpiryDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new TravelDocument("AB123", "Belarus",
                        DocumentType.PASSPORT, null));
    }

    @Test
    void acceptsAllDocumentTypes() {
        assertDoesNotThrow(() -> new TravelDocument(
                "P001", "Zimbabwe", DocumentType.PASSPORT,
                LocalDate.of(2030, 1, 1)));

        assertDoesNotThrow(() -> new TravelDocument(
                "V001", "Belarus", DocumentType.VISA,
                LocalDate.of(2028, 1, 1)));

        assertDoesNotThrow(() -> new TravelDocument(
                "N001", "Zimbabwe", DocumentType.NATIONAL_ID,
                LocalDate.of(2035, 1, 1)));
    }

    @Test
    void renewsDocumentUntilNewExpiryDate() {
        TravelDocument document = createDocument();
        LocalDate newExpiry = LocalDate.of(2035, 6, 30);

        document.renewUntil(newExpiry);

        assertTrue(document.validOn(LocalDate.of(2034, 1, 1)));
        assertTrue(document.validOn(newExpiry));
        assertFalse(document.validOn(newExpiry.plusDays(1)));
    }

    @Test
    void rejectsNullRenewalDate() {
        TravelDocument document = createDocument();

        assertThrows(IllegalArgumentException.class,
                () -> document.renewUntil(null));
    }

    @Test
    void considersDocumentValidBeforeExpiry() {
        TravelDocument document = createDocument();

        assertTrue(document.validOn(LocalDate.of(2030, 1, 1)));
    }

    @Test
    void considersDocumentValidOnExpiryDate() {
        TravelDocument document = createDocument();

        assertTrue(document.validOn(LocalDate.of(2030, 12, 31)));
    }

    @Test
    void considersDocumentInvalidAfterExpiry() {
        TravelDocument document = createDocument();

        assertFalse(document.validOn(LocalDate.of(2031, 1, 1)));
    }

    @Test
    void returnsFalseForNullValidityDate() {
        TravelDocument document = createDocument();

        assertFalse(document.validOn(null));
    }

    @Test
    void calculatesDaysRemaining() {
        TravelDocument document = createDocument();

        assertEquals(10, document.daysRemaining(
                LocalDate.of(2030, 12, 21)));
    }

    @Test
    void calculatesZeroDaysOnExpiryDate() {
        TravelDocument document = createDocument();

        assertEquals(0, document.daysRemaining(
                LocalDate.of(2030, 12, 31)));
    }

    @Test
    void calculatesNegativeDaysAfterExpiry() {
        TravelDocument document = createDocument();

        assertEquals(-5, document.daysRemaining(
                LocalDate.of(2031, 1, 5)));
    }
}
