package Data.models.booking.Requests;
import lombok.*;
import lombok.experimental.Accessors;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AuthUserRequestsBody {

        private String username;
        private String password;


}
