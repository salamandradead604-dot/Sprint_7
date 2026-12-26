package ru.yandex.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.model.Courier;
import ru.yandex.praktikum.model.CourierLogin;
import ru.yandex.praktikum.steps.CourierSteps;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest extends BaseTest {

    private static final String PASSWORD = "1234";
    private static final String FIRST_NAME = "saske";
    private static final String WRONG_PASSWORD = "0000";
    private static final String ACCOUNT_NOT_FOUND_MESSAGE = "Учетная запись не найдена";
    private static final String INSUFFICIENT_DATA_MESSAGE = "Недостаточно данных для входа";

    private CourierSteps courierSteps;
    private String login;
    private Courier courier;

    @Before
    public void setUp() {
        courierSteps = new CourierSteps();
        login = "courier_" + UUID.randomUUID();
        courier = new Courier(login, PASSWORD, FIRST_NAME);
        courierSteps.createCourier(courier).statusCode(201);
    }

    @Test
    @DisplayName("Логин курьера: успех")
    @Description("Курьер может авторизоваться, возвращается 200 и id")
    public void loginSuccess() {
        courierSteps.loginCourier(new CourierLogin(login, PASSWORD))
                .statusCode(200)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Логин курьера: без логина")
    @Description("Если не передать login, запрос возвращает 400")
    public void loginWithoutLogin() {
        courierSteps.loginCourier(new CourierLogin(null, PASSWORD))
                .statusCode(400)
                .body("message", equalTo(INSUFFICIENT_DATA_MESSAGE));
    }

    @Test
    @DisplayName("Логин курьера: без пароля")
    @Description("Если не передать password, запрос возвращает 400")
    public void loginWithoutPassword() {
        courierSteps.loginCourier(new CourierLogin(login, ""))
                .statusCode(400)
                .body("message", equalTo(INSUFFICIENT_DATA_MESSAGE));

    }
    @Test
    @DisplayName("Логин курьера: неверный пароль")
    @Description("Если указать неверный пароль, запрос возвращает 404")
    public void loginWithWrongPassword() {
        courierSteps.loginCourier(new CourierLogin(login, WRONG_PASSWORD))
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND_MESSAGE));
    }

    @Test
    @DisplayName("Логин курьера: несуществующий пользователь")
    @Description("Если авторизоваться под несуществующим пользователем, запрос возвращает 404")
    public void loginNonExistentUser() {
        courierSteps.loginCourier(new CourierLogin("nonexistent_" + UUID.randomUUID(), PASSWORD))
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND_MESSAGE));
    }

    @After
    public void tearDown() {
        ValidatableResponse loginResponse =
                courierSteps.loginCourier(new CourierLogin(login, PASSWORD));
        Integer courierId = loginResponse.extract().path("id");
        if (courierId != null) {
            courierSteps.deleteCourier(courierId);
        }
    }
}