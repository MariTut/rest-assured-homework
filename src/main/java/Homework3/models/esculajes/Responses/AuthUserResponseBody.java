package Homework3.models.esculajes.Responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AuthUserResponseBody {

    private int id;
    private String email;
    private String password;
    private String name;
    private String role;
    private String avatar;
    private String creationAt;
    private String updatedAt;


}
