package Homework3.models.booking.Requests.Update;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;


@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class UpdateRequestBody {

    private String firstname;
    private String lastname;

}
