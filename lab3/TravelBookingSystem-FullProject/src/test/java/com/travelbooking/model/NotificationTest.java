package com.travelbooking.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class NotificationTest {

    @Test
    void shouldCreateNotification() {
        Notification notification =
                new Notification("customer@example.com", "Booking confirmed");

        assertEquals("customer@example.com", notification.getRecipient());
        assertEquals("Booking confirmed", notification.getMessage());
        assertFalse(notification.isRead());
        assertTrue(notification.isUnread());
        assertNotNull(notification.getCreated());
    }

    @Test
    void shouldMarkNotificationAsRead() {
        Notification notification =
                new Notification("customer@example.com", "Booking confirmed");

        notification.markRead();

        assertTrue(notification.isRead());
        assertFalse(notification.isUnread());
    }

    @Test
    void shouldUpdateMessage() {
        Notification notification =
                new Notification("customer@example.com", "Old message");

        notification.updateMessage("New message");

        assertEquals("New message", notification.getMessage());
    }

    @Test
    void shouldRejectNullOrBlankMessageUpdates() {
        Notification notification =
                new Notification("customer@example.com", "Old message");

        assertThrows(IllegalArgumentException.class,
                () -> notification.updateMessage(null));

        assertThrows(IllegalArgumentException.class,
                () -> notification.updateMessage(" "));
    }

    @Test
    void shouldRejectInvalidRecipient() {
        assertThrows(IllegalArgumentException.class,
                () -> new Notification(null, "Message"));

        assertThrows(IllegalArgumentException.class,
                () -> new Notification(" ", "Message"));
    }

    @Test
    void shouldRejectInvalidInitialMessage() {
        assertThrows(IllegalArgumentException.class,
                () -> new Notification("customer@example.com", null));

        assertThrows(IllegalArgumentException.class,
                () -> new Notification("customer@example.com", " "));
    }

    @Test
    void shouldKeepCreationTimeUnchangedAfterMessageUpdate() {
        Notification notification =
                new Notification("customer@example.com", "Old message");

        LocalDateTime created = notification.getCreated();

        notification.updateMessage("Updated message");

        assertEquals(created, notification.getCreated());
    }
}
