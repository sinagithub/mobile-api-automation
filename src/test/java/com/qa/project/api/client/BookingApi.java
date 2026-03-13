package com.qa.project.api.client;

import com.qa.project.api.endpoints.EndPoints;
import com.qa.project.api.request.AuthRequest;
import com.qa.project.api.request.BookingRequest;
import com.qa.project.api.response.AuthResponse;
import com.qa.project.api.models.Booking;
import com.qa.project.api.response.CreateBookingResponse;

public class BookingApi extends ApiClient {

    public AuthResponse createAuthToken(AuthRequest body) {
        return post(EndPoints.AUTH, body)
                .then()
                .statusCode(200)
                .log().all()
                .extract()
                .as(AuthResponse.class);
    }

    public CreateBookingResponse createBooking(BookingRequest body) {
        return post(EndPoints.BOOKING, body)
                .then().log().all()
                .statusCode(200)
                .extract()
                .as(CreateBookingResponse.class);
    }

    public Booking getBooking(int bookingId) {
        String endpoint = EndPoints.BOOKING + "/" + bookingId;

        return get(endpoint)
                .then().log().all()
                .statusCode(200)
                .extract()
                .as(Booking.class);
    }

    public Booking updateBooking(String token, int bookingId, BookingRequest body) {
        String endpoint = EndPoints.BOOKING + "/" + bookingId;

        return putWithAccessToken(endpoint, token, body)
                .then()
                .statusCode(200)
                .extract()
                .as(Booking.class);
    }

    public void deleteBooking(String token, int bookingId) {
        String endpoint = EndPoints.BOOKING + "/" + bookingId;

        deleteWithAccessToken(endpoint, token)
                .then().log().all()
                .statusCode(201);
    }
}