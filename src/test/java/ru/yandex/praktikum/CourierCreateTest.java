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

public class CourierCreateTest extends BaseTest {

    private static final String PASSWORD = "1234";
    private static final String FIRST_NAME = "saske";
    private static final String DUPLICATE_LOGIN_MESSAGE =
            "Этот логин уже используется. Попробуйте другой.";
    private static final String INSUFFICIENT_DATA_MESSAGE =
            "Недостаточно данных для создания учетной записи";

    private CourierSteps courierSteps;
    private String login;
    private Courier courier;

    @Before
    public void setUp() {
        courierSteps = new CourierSteps();
        login = "courier_" + UUID.randomUUID();
        courier = new Courier(login, PASSWORD, FIRST_NAME);
    }

    @Test
    @DisplayName("Создание курьера: успех")
    @Description("Курьера можно создать, возвращается 201 и ok: true")
    public void createCourierSuccess() {
        courierSteps.createCourier(courier)
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Создание курьера: дубликат логина")
    @Description("Нельзя создать двух одинаковых курьеров, возвращается 409")
    public void createCourierDuplicateLogin() {
        courierSteps.createCourier(courier).statusCode(201);

        courierSteps.createCourier(courier)
                .statusCode(409)
                .body("message", equalTo(DUPLICATE_LOGIN_MESSAGE));
    }

    @Test
    @DisplayName("Создание курьера: без логина")
    @Description("Если не передать login, запрос возвращает 400")
    public void createCourierWithoutLogin() {
        Courier courierWithoutLogin = new Courier(null, PASSWORD, FIRST_NAME);

        courierSteps.createCourier(courierWithoutLogin)
                .statusCode(400)
                .body("message", equalTo(INSUFFICIENT_DATA_MESSAGE));
    }

    @Test
    @DisplayName("Создание курьера: без пароля")
    @Description("Если не передать password, запрос возвращает 400")
    public void createCourierWithoutPassword() {
        Courier courierWithoutPassword = new Courier(login, null, FIRST_NAME);

        courierSteps.createCourier(courierWithoutPassword)
                .statusCode(400)
                .body("message", equalTo(INSUFFICIENT_DATA_MESSAGE));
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