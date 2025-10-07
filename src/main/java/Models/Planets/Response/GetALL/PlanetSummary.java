package Models.Planets.Response.GetALL;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized

public class PlanetSummary {
    private String uid;
    private String name;
    private String url;
}
