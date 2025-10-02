package Homework3.models.booking.Responses.Create;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class BookingDates {

    private String checkin;
    private String checkout;

}
