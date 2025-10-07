package data;

import java.util.List;

public class Constants {

    public static class ContinentConstants {


        public static final List<String>
                EXPECTED_CONTINENT_NAMES = List.of(
                "Africa",
                "Antarctica",
                "Asia",
                "Europe",
                "Ocenania",
                "The Americas"),

        CONTINENTS_START_A_END_CA = List.of("Africa", "Antarctica");


        public static final String SCODE_REGEX = "^[A-Z]{2}$",
                ADDED_SUCCESSFULLY = "Content Added Successfully",
                SOAP = "http://schemas.xmlsoap.org/soap/envelope/",
                NS = "http://interfaces.soap.springboot.example.com";


    }
}
