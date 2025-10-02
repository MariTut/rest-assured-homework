package Models.Planets.Response.GetPlanet;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class PlanetProperties {

    private String name;
    private String climate;
    private String surface_water;
    private String diameter;
    private String rotation_period;
    private String terrain;
    private String gravity;
    private String orbital_period;
    private String population;
    private String url;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime created;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime edited;
}
