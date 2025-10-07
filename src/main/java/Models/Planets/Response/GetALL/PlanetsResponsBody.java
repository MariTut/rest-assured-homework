package Models.Planets.Response.GetALL;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class PlanetsResponsBody {

    private String message;
    private int total_records;
    private int total_pages;
    private String previous;
    private String next;

    private List<PlanetSummary> results;

    private String apiVersion;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    public LocalDateTime timestamp;

    private Support support;
    private Social social;


}
