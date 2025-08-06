import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import steps.OrderSteps;

import java.util.Arrays;
import java.util.stream.Stream;
import java.util.List;


import static constants.Urls.URL;

public class CreateOrderTest {

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = URL;
    }

    @ParameterizedTest
    @MethodSource("orderParam")
    @DisplayName("Создание заказа")
    @Description(value = "Изменение цветов в заказе")
    public void creatingOrderSuccess(String firstName, String lastName, String address, String metroStation, String phone, int rentTime, String deliveryDate, String comment, List<String> color) {
        OrderSteps orderSteps = new OrderSteps();
        orderSteps.createOrder(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
        Response createOrderResponse = orderSteps.createOrder(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
        orderSteps.checkOrderTrackNotNullNew(createOrderResponse);
    }
    static Stream<Arguments> orderParam() {
        return Stream.of(
                Arguments.of("Naruto", "Uchiha", "Konoha, 142 apt.", "8", "+7 800 355 35 35", 14, "2020-06-06", "Saske, come back to Konoha", Arrays.asList("BLACK")),
                Arguments.of("Naruto", "Uchiha", "Konoha, 142 apt.", "8", "+7 800 355 35 35", 14, "2020-06-06", "Saske, come back to Konoha", Arrays.asList("GREY")),
                Arguments.of("Naruto", "Uchiha", "Konoha, 142 apt.", "8", "+7 800 355 35 35", 14, "2020-06-06", "Saske, come back to Konoha", Arrays.asList("BLACK", "GREY")),
                Arguments.of("Naruto", "Uchiha", "Konoha, 142 apt.", "8", "+7 800 355 35 35", 14, "2020-06-06", "Saske, come back to Konoha", Arrays.asList())
        );
    }
}
