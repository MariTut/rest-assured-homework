package Models.Booking.Response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
@JsonPropertyOrder({
        "additionalneeds",
        "lastname",
        "totalprice",
        "depositpaid",
        "firstname",
        "bookingdates",
})

public class UpdateResponseBody {

    @JsonProperty("additionalneeds")
    private String additionalNeeds;

    private BookingDatesRes bookingdates;

    @JsonProperty("depositpaid")
    private Boolean depositPaid;

    @JsonProperty("totalprice")
    private Integer totalPrice;

    @JsonProperty("lastname")
    private String lastName;

    @JsonProperty("firstname")
    private String firstName;

    @JsonProperty("passportNo")
    private String passportNo;


}

