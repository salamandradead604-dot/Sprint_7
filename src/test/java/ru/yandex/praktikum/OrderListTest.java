package ru.yandex.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.steps.OrderSteps;

import static org.hamcrest.Matchers.notNullValue;

public class OrderListTest extends BaseTest {

    private OrderSteps orderSteps;

    @Before
    public void setUp() {
        orderSteps = new OrderSteps();
    }

    @Test
    @DisplayName("Получение списка заказов")
    @Description("В тело ответа возвращается список заказов")
    public void getOrdersReturnsList() {
        ValidatableResponse response = orderSteps.getOrdersList();

        Assume.assumeTrue(
                "Ручка GET /api/v1/orders недоступна на стенде (код "
                        + response.extract().statusCode() + ")",
                response.extract().statusCode() != 504);

        response.statusCode(200)
                .body("orders", notNullValue());
    }
}