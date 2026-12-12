package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReviewTest {

    private Review createReview(int score) {
        return new Review(
                "Thoko",
                score,
                "Excellent service",
                LocalDate.of(2026, 12, 10)
        );
    }

    @Test
    void shouldReturnReviewDetails() {
        Review review = createReview(5);

        assertEquals("Thoko", review.getAuthor());
        assertEquals(5, review.getScore());
        assertEquals("Excellent service", review.getComment());
        assertEquals(LocalDate.of(2026, 12, 10), review.getDate());
    }

    @Test
    void shouldRecognisePositiveReviews() {
        assertTrue(createReview(4).isPositive());
        assertTrue(createReview(5).isPositive());
    }

    @Test
    void shouldRecogniseNegativeReviews() {
        assertFalse(createReview(1).isPositive());
        assertFalse(createReview(2).isPositive());
        assertFalse(createReview(3).isPositive());
    }

    @Test
    void shouldEditComment() {
        Review review = createReview(5);

        review.editComment("  Very good experience  ");

        assertEquals("Very good experience", review.getComment());
    }

    @Test
    void shouldRejectInvalidComment() {
        Review review = createReview(4);

        assertThrows(IllegalArgumentException.class,
                () -> review.editComment(null));

        assertThrows(IllegalArgumentException.class,
                () -> review.editComment(" "));
    }

    @Test
    void shouldRejectInvalidReviewDetails() {
        LocalDate date = LocalDate.now();

        assertThrows(IllegalArgumentException.class,
                () -> new Review(null, 5, "Good", date));

        assertThrows(IllegalArgumentException.class,
                () -> new Review("Thoko", 0, "Good", date));

        assertThrows(IllegalArgumentException.class,
                () -> new Review("Thoko", 6, "Good", date));

        assertThrows(IllegalArgumentException.class,
                () -> new Review("Thoko", 5, "", date));

        assertThrows(IllegalArgumentException.class,
                () -> new Review("Thoko", 5, "Good", null));
    }
}
