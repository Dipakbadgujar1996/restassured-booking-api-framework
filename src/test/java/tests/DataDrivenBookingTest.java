package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import pojo.Booking;
import pojo.BookingDates;
import utils.SpecBuilder;

public class DataDrivenBookingTest {

    @DataProvider(name = "bookingData")
    public Object[][] bookingData() {

        return new Object[][] {

                {"Dipak", "Badgujar", 5000},
                {"Rahul", "Sharma", 3000},
                {"Amit", "Patel", 7000}
        };
    }

    @Test(dataProvider = "bookingData")
    public void createBookingWithMultipleData(
            String firstName,
            String lastName,
            int price) {

        // =========================
        // Booking Dates
        // =========================

        BookingDates bookingDates = new BookingDates();

        bookingDates.setCheckin("2026-06-01");
        bookingDates.setCheckout("2026-06-10");

        // =========================
        // Booking Object
        // =========================

        Booking booking = new Booking();

        booking.setFirstname(firstName);
        booking.setLastname(lastName);
        booking.setTotalprice(price);
        booking.setDepositpaid(true);
        booking.setBookingdates(bookingDates);
        booking.setAdditionalneeds("Breakfast");

        // =========================
        // Send Request
        // =========================

        Response response =

                given()
                    .spec(SpecBuilder.getRequestSpec())
                    .body(booking)

                .when()
                    .post("/booking")

                .then()
                    .spec(SpecBuilder.getResponseSpec(200))
                    .extract()
                    .response();

        System.out.println(response.asPrettyString());

        int bookingId =
                response.jsonPath().getInt("bookingid");

        Assert.assertTrue(bookingId > 0);
    }
}