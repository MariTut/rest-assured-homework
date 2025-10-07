package Data.models.booking.Responses.Create;

import lombok.*;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class CreateResponseBody {

        private int bookingid;
        private Booking booking;


}
