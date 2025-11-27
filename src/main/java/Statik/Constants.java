package Statik;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;

public class Constants {
    // Базовая конфигурация API
    public static final String HOST = "https://qa-scooter.praktikum-services.ru";



    public static void setupRestAssured() {
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri(HOST)
                .setContentType(ContentType.JSON)
                .build();

        RestAssured.config = RestAssured
                .config()
                .logConfig(LogConfig.logConfig()
                        .enableLoggingOfRequestAndResponseIfValidationFails());
    }
}