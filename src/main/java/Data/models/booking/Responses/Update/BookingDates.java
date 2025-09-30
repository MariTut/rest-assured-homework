package Data.models.booking.Responses.Update;

import lombok.*;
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


