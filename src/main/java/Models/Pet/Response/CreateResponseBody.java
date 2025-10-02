package Models.Pet.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

import java.time.OffsetDateTime;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
@JsonPropertyOrder({"quantity", "petId", "id", "shipDate", "complete", "status"})
public class CreateResponseBody {
    private int petId;
    private int id;
    private int quantity;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime shipDate;


    private String status;
    private Boolean complete;

}