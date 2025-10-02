package Homework3.models.booking.Requests.Create;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;


@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class BookingDatesForCreate {

    private String checkin;
    private String checkout;

}
