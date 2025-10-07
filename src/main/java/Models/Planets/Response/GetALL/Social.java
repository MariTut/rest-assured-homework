package Models.Planets.Response.GetALL;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class Social {

    private String discord;
    private String reddit;
    private String github;

}
