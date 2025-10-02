package Models.Booking.Request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;


@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateRequestBody {


    @JsonProperty("firstname")
    private String firstnName;

    @JsonProperty("lastname")
    private String lastName;

    @JsonProperty("totalprice")
    private Integer totalPrice;

    @JsonProperty("depositpaid")
    private Boolean depositPaid;


    private BookingDatesReq bookingdates;

    @JsonProperty("additionalneeds")
    private String additionalNeeds;



    @JsonIgnore
    private Double saleprice;

    @JsonProperty("passportNo")
    private String passportNo;


}
