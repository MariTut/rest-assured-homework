package Data;

import java.util.Arrays;
import java.util.List;

public class Constants {


    public static final String RESPONSE_SHOULD_NOT_BE_NULL = "Response should not be null";
    public static final String ADMIN_ACCESS_MESSAGE =
            "Hello, you have access to a protected resource that requires admin role and read authority.";
    public static final String BASE_URL_LOCAL="http://localhost:8086";
    public static final String BASE_URL_PET="https://petstore3.swagger.io";
    public static final  List<String> expectedRoles = Arrays.asList(
            "READ_PRIVILEGE",
            "WRITE_PRIVILEGE",
            "DELETE_PRIVILEGE",
            "UPDATE_PRIVILEGE",
            "ROLE_ADMIN"
    );



}
