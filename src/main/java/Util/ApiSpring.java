package Util;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import springSecurity.invoker.ApiClient;
import springSecurity.invoker.JacksonObjectMapper;

import static Data.Constants.BASE_URL_LOCAL;
import static io.restassured.config.ObjectMapperConfig.objectMapperConfig;
import static io.restassured.config.RestAssuredConfig.config;

public class ApiSpring {

        public  ApiClient getApiClientForSpring(){
        return ApiClient.api(ApiClient.Config.apiConfig()
                .reqSpecSupplier(() -> new RequestSpecBuilder()
                        .setConfig(config().objectMapperConfig(objectMapperConfig()
                                .defaultObjectMapper(JacksonObjectMapper.jackson())))
                        .addFilter(new ErrorLoggingFilter())
                        .addFilter(new AllureRestAssured())
                        .setBaseUri(BASE_URL_LOCAL)));
    }



    public ApiClient getApiClientWithToken(String accessToken) {
        return ApiClient.api(ApiClient.Config.apiConfig()
                .reqSpecSupplier(() -> new RequestSpecBuilder()
                        //.log(LogDetail.ALL)
                        .setConfig(config().objectMapperConfig(objectMapperConfig()
                                .defaultObjectMapper(JacksonObjectMapper.jackson())))
                        .addFilter(new ErrorLoggingFilter())
                        .addFilter(new AllureRestAssured())
                        .setBaseUri(BASE_URL_LOCAL)
                        .addHeader("Authorization", "Bearer " + accessToken)));

    }



    public ApiClient getApiClientWithRefreshToken( ) {
        return ApiClient.api(ApiClient.Config.apiConfig()
                .reqSpecSupplier(() -> new RequestSpecBuilder()
                        //.log(LogDetail.ALL)
                        .setConfig(config().objectMapperConfig(objectMapperConfig()
                                .defaultObjectMapper(JacksonObjectMapper.jackson())))
                        .addFilter(new ErrorLoggingFilter())
                        .addFilter(new AllureRestAssured())
                        .setBaseUri(BASE_URL_LOCAL)));

    }

}
