package com.qa.project.api.tests;

import com.qa.project.api.client.BookingApi;
import com.qa.project.api.request.AuthRequest;
import com.qa.project.api.request.BookingRequest;
import com.qa.project.api.response.AuthResponse;
import com.qa.project.api.models.Booking;
import com.qa.project.api.models.BookingDates;
import com.qa.project.api.response.CreateBookingResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("api")
public class BookingApiTests {

    private BookingApi bookingApi;

    @BeforeEach
    public void setUp() {
        bookingApi = new BookingApi();
    }

    @Test
    public void shouldCreateAuthToken() {
        AuthResponse authResponse = bookingApi.createAuthToken(
                new AuthRequest("admin", "password123")
        );

        assertNotNull(authResponse);
        assertNotNull(authResponse.getToken());
        assertFalse(authResponse.getToken().isBlank());
    }

    @Test
    public void shouldCreateBooking() {
        CreateBookingResponse response = bookingApi.createBooking(createBookingRequest());

        assertNotNull(response);
        assertTrue(response.getBookingid() > 0);
        assertNotNull(response.getBooking());

        Booking booking = response.getBooking();
        assertEquals("John", booking.getFirstname());
        assertEquals("Doe", booking.getLastname());
        assertEquals(150, booking.getTotalprice());
        assertTrue(booking.isDepositpaid());
        assertEquals("2026-03-13", booking.getBookingdates().getCheckin());
        assertEquals("2026-03-20", booking.getBookingdates().getCheckout());
        assertEquals("Breakfast", booking.getAdditionalneeds());
    }

    @Test
    public void shouldGetBookingById() {
        CreateBookingResponse created = bookingApi.createBooking(createBookingRequest());

        Booking booking = bookingApi.getBooking(created.getBookingid());

        assertNotNull(booking);
        assertEquals("John", booking.getFirstname());
        assertEquals("Doe", booking.getLastname());
        assertEquals(150, booking.getTotalprice());
        assertTrue(booking.isDepositpaid());
        assertEquals("2026-03-13", booking.getBookingdates().getCheckin());
        assertEquals("2026-03-20", booking.getBookingdates().getCheckout());
        assertEquals("Breakfast", booking.getAdditionalneeds());
    }

    @Test
    public void shouldUpdateBooking() {
        AuthResponse authResponse = bookingApi.createAuthToken(
                new AuthRequest("admin", "password123")
        );

        CreateBookingResponse created = bookingApi.createBooking(createBookingRequest());

        BookingRequest updateRequest = new BookingRequest();
        updateRequest.setFirstname("Jane");
        updateRequest.setLastname("Smith");
        updateRequest.setTotalprice(250);
        updateRequest.setDepositpaid(false);

        BookingDates dates = new BookingDates();
        dates.setCheckin("2026-04-01");
        dates.setCheckout("2026-04-10");
        updateRequest.setBookingdates(dates);
        updateRequest.setAdditionalneeds("Lunch");

        Booking updated = bookingApi.updateBooking(
                authResponse.getToken(),
                created.getBookingid(),
                updateRequest
        );

        assertEquals("Jane", updated.getFirstname());
        assertEquals("Smith", updated.getLastname());
        assertEquals(250, updated.getTotalprice());
        assertFalse(updated.isDepositpaid());
        assertEquals("2026-04-01", updated.getBookingdates().getCheckin());
        assertEquals("2026-04-10", updated.getBookingdates().getCheckout());
        assertEquals("Lunch", updated.getAdditionalneeds());
    }

    @Test
    public void shouldDeleteBooking() {
        AuthResponse authResponse = bookingApi.createAuthToken(
                new AuthRequest("admin", "password123")
        );

        CreateBookingResponse created = bookingApi.createBooking(createBookingRequest());

        assertDoesNotThrow(() ->
                bookingApi.deleteBooking(authResponse.getToken(), created.getBookingid())
        );
    }

    private BookingRequest createBookingRequest() {
        BookingDates dates = new BookingDates();
        dates.setCheckin("2026-03-13");
        dates.setCheckout("2026-03-20");

        BookingRequest request = new BookingRequest();
        request.setFirstname("John");
        request.setLastname("Doe");
        request.setTotalprice(150);
        request.setDepositpaid(true);
        request.setBookingdates(dates);
        request.setAdditionalneeds("Breakfast");

        return request;
    }
}