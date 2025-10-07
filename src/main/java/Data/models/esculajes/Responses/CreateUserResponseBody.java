package Data.models.esculajes.Responses;
import lombok.*;
import lombok.experimental.Accessors;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Accessors(chain = true)


 //რეკორდ კლასი
public record CreateUserResponseBody (
        Integer id,
        String email,
        String password,
        String name,
        String role,
        String avatar,
        String creationAt,
        String updatedAt){


}
