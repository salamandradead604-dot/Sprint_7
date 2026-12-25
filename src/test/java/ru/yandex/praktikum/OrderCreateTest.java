package ru.yandex.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.praktikum.model.Order;
import ru.yandex.praktikum.steps.OrderSteps;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class OrderCreateTest extends BaseTest {

    private static final String FIRST_NAME = "Naruto";
    private static final String LAST_NAME = "Uchiha";
    private static final String ADDRESS = "Konoha, 142 apt.";
    private static final String METRO_STATION = "4";
    private static final String PHONE = "+7 800 355 35 35";
    private static final int RENT_TIME = 5;
    private static final String DELIVERY_DATE = "2020-06-06";
    private static final String COMMENT = "Saske, come back to Konoha";

    private final List<String> color;
    private OrderSteps orderSteps;

    public OrderCreateTest(List<String> color, String description) {
        this.color = color;
    }

    @Parameterized.Parameters(name = "Цвет: {1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {Collections.singletonList("BLACK"), "BLACK"},
                {Collections.singletonList("GREY"), "GREY"},
                {Arrays.asList("BLACK", "GREY"), "BLACK и GREY"},
                {null, "без цвета"}
        });
    }

    @Before
    public void setUp() {
        orderSteps = new OrderSteps();
    }

    @Test
    @DisplayName("Создание заказа с разными вариантами цвета")
    @Description("Параметризованный тест: код 201, в теле есть track")
    public void createOrderWithColor() {
        Order order = new Order(
                FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION,
                PHONE, RENT_TIME, DELIVERY_DATE, COMMENT, color);

        orderSteps.createOrder(order)
                .statusCode(201)
                .body("track", notNullValue());
    }
}