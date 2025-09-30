package Data.models.booking.Requests.Update;
import lombok.*;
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
