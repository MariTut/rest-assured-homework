package RestAndSoap.api;

import api_docs.invoker.ApiClient;
import api_docs.invoker.JacksonObjectMapper;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;

import static io.restassured.RestAssured.config;
import static io.restassured.config.ObjectMapperConfig.objectMapperConfig;

public class ApiClientFactory {

    private static final String BASE_URL_LOCAL = "http://localhost:8086";

    public ApiClient getApiClient() {
        return ApiClient.api(ApiClient.Config.apiConfig()
                .reqSpecSupplier(() -> new RequestSpecBuilder()
                        .setConfig(config().objectMapperConfig(objectMapperConfig()
                                .defaultObjectMapper(JacksonObjectMapper.jackson())))
                        .addFilter(new AllureRestAssured())
                        .setBaseUri(BASE_URL_LOCAL)));
    }


    public ApiClient getApiClientWithToken(String accessToken) {
        return ApiClient.api(ApiClient.Config.apiConfig()
                .reqSpecSupplier(() -> new RequestSpecBuilder()
                        .setConfig(config().objectMapperConfig(objectMapperConfig()
                                .defaultObjectMapper(JacksonObjectMapper.jackson())))
                        .addFilter(new ErrorLoggingFilter())
                        .addFilter(new AllureRestAssured())
                        .setBaseUri(BASE_URL_LOCAL)
                        .addHeader("Authorization", "Bearer " + accessToken)));
    }



}
