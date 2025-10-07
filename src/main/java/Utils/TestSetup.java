package Utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.mapper.ObjectMapperType;
import io.restassured.path.json.mapper.factory.Jackson2ObjectMapperFactory;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Type;

import static io.restassured.config.ObjectMapperConfig.objectMapperConfig;

public class TestSetup {
    @BeforeSuite
    public void setup() {

        RestAssured.config = RestAssuredConfig.config().objectMapperConfig(
                objectMapperConfig()
                        .defaultObjectMapperType(ObjectMapperType.JACKSON_2)
                        .jackson2ObjectMapperFactory((cls, charset) -> {
                            ObjectMapper mapper = new ObjectMapper();
                            mapper.registerModule(new JavaTimeModule());
                            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
                            return mapper;
                        })
        );


        RestAssured.filters(new AllureRestAssured()
                .setRequestAttachmentName("API Request")
                .setResponseAttachmentName("API Response")

        );
    }
}
