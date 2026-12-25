package ru.yandex.praktikum.steps;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.yandex.praktikum.model.Order;

import static io.restassured.RestAssured.given;

public class OrderSteps {

    public static final String ORDERS_PATH = "/api/v1/orders";

    @Step("Создать заказ")
    public ValidatableResponse createOrder(Order order) {
        return given()
                .body(order)
                .when()
                .post(ORDERS_PATH)
                .then();
    }

    @Step("Получить список заказов")
    public ValidatableResponse getOrdersList() {
        return given()
                .when()
                .get(ORDERS_PATH)
                .then();
    }
}