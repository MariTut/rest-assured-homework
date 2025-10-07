package Dataprovider;

import Models.Booking.Request.UpdateRequestBody;
import Steps.BookingSteps;
import org.testng.annotations.DataProvider;


public class BookingDataProvider {

    BookingSteps bookingSteps = new BookingSteps();

    @DataProvider(name = "bookingData")
    public Object[][] bookingData() {

        UpdateRequestBody booking1 = bookingSteps.createBookingBody();
        UpdateRequestBody booking2 = bookingSteps.createBookingBody();

        return new Object[][]{
                {booking1},
                {booking2}
        };
    }


}
