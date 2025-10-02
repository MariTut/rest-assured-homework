package Models.Planets.Response.GetALL;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class Support {

    private String contact;
    private String donate;


    private Map<String, PartnerDiscount> partnerDiscounts;
}
