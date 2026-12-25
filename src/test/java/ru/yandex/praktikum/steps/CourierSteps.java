package ru.yandex.praktikum.steps;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.yandex.praktikum.model.Courier;
import ru.yandex.praktikum.model.CourierLogin;

import static io.restassured.RestAssured.given;

public class CourierSteps {

    public static final String COURIER_PATH = "/api/v1/courier";
    public static final String COURIER_LOGIN_PATH = "/api/v1/courier/login";

    @Step("Создать курьера")
    public ValidatableResponse createCourier(Courier courier) {
        return given()
                .body(courier)
                .when()
                .post(COURIER_PATH)
                .then();
    }

    @Step("Логин курьера")
    public ValidatableResponse loginCourier(CourierLogin courierLogin) {
        return given()
                .body(courierLogin)
                .when()
                .post(COURIER_LOGIN_PATH)
                .then();
    }

    @Step("Удалить курьера по id")
    public ValidatableResponse deleteCourier(int courierId) {
        return given()
                .pathParam("id", courierId)
                .when()
                .delete(COURIER_PATH + "/{id}")
                .then();
    }
}