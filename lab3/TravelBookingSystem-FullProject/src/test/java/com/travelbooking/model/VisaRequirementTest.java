
package com.travelbooking.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VisaRequirementTest {

    @Test
    void shouldCreateVisaRequirement() {
        VisaRequirement visa = new VisaRequirement("Zimbabwe", "Belarus", true, 180);

        assertEquals("Zimbabwe", visa.getNationality());
        assertEquals("Belarus", visa.getDestination());
        assertTrue(visa.requiresVisa());
        assertEquals(180, visa.getMinimumValidityDays());
    }

    @Test
    void shouldCreateRequirementWhenVisaIsNotRequired() {
        VisaRequirement visa = new VisaRequirement("Belarus", "Zimbabwe", false, 0);

        assertFalse(visa.requiresVisa());
    }

    @Test
    void shouldRejectNullNationality() {
        assertThrows(IllegalArgumentException.class,
                () -> new VisaRequirement(null, "Belarus", true, 180));
    }

    @Test
    void shouldRejectNullDestination() {
        assertThrows(IllegalArgumentException.class,
                () -> new VisaRequirement("Zimbabwe", null, true, 180));
    }

    @Test
    void shouldRejectNegativeValidityDaysInConstructor() {
        assertThrows(IllegalArgumentException.class,
                () -> new VisaRequirement("Zimbabwe", "Belarus", true, -1));
    }

    @Test
    void shouldUpdateValidityDays() {
        VisaRequirement visa = new VisaRequirement("Zimbabwe", "Belarus", true, 180);

        visa.updateValidityDays(90);

        assertEquals(90, visa.getMinimumValidityDays());
    }

    @Test
    void shouldRejectNegativeUpdatedValidityDays() {
        VisaRequirement visa = new VisaRequirement("Zimbabwe", "Belarus", true, 180);

        assertThrows(IllegalArgumentException.class,
                () -> visa.updateValidityDays(-1));
    }

    @Test
    void shouldAcceptDocumentWithExactMinimumValidity() {
        VisaRequirement visa = new VisaRequirement("Zimbabwe", "Belarus", true, 180);

        assertTrue(visa.documentMeetsValidity(180));
    }

    @Test
    void shouldAcceptDocumentWithMoreThanMinimumValidity() {
        VisaRequirement visa = new VisaRequirement("Zimbabwe", "Belarus", true, 180);

        assertTrue(visa.documentMeetsValidity(200));
    }

    @Test
    void shouldRejectDocumentWithLessThanMinimumValidity() {
        VisaRequirement visa = new VisaRequirement("Zimbabwe", "Belarus", true, 180);

        assertFalse(visa.documentMeetsValidity(179));
    }
}
