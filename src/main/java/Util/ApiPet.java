package Util;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import petStore.v3.invoker.ApiClient;
import petStore.v3.invoker.JacksonObjectMapper;

import static Data.Constants.BASE_URL_PET;
import static io.restassured.RestAssured.config;
import static io.restassured.config.ObjectMapperConfig.objectMapperConfig;

public class ApiPet {


    public  ApiClient getApiClientForPet(){
        return ApiClient.api(ApiClient.Config.apiConfig()
                .reqSpecSupplier(() -> new RequestSpecBuilder()
//                        .log(LogDetail.ALL)
                        .setConfig(config().objectMapperConfig(objectMapperConfig()
                                .defaultObjectMapper(JacksonObjectMapper.jackson())))
                        .addFilter(new ErrorLoggingFilter())
                        .addFilter(new AllureRestAssured())
                        .setBaseUri(BASE_URL_PET)
                        .setBasePath("/api/v3")
                ));

    }







}
