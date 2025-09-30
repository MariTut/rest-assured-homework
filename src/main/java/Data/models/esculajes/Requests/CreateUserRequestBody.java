package Data.models.esculajes.Requests;
import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class CreateUserRequestBody {

    private String name;
    private String email;
    private String password;
    private String role;
    private String avatar;

}



