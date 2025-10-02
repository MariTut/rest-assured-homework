package Models.Planets.Response.GetPlanet;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.jackson.Jacksonized;

@Getter
@Setter
@Accessors(chain = true, fluent = true)
@Jacksonized
public class PartnerDiscounts {


    private DiscountDetail saberMasters;
    private DiscountDetail heartMath;
}
