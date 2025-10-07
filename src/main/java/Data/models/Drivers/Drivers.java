package Data.models.Drivers;

import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class Drivers {
    String driverId;
    String permanentNumber;
    String code;
    String url;
    String givenName;
    String familyName;
    String dateOfBirth;
    String nationality;

}
