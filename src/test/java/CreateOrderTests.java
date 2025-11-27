import Info.OrderInfo;
import Steps.OrderSteps;
import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.hamcrest.CoreMatchers.notNullValue;

@RunWith(Parameterized.class)
public class CreateOrderTests {

    private final List<String> scooterColors;
    private final OrderSteps orderSteps = new OrderSteps();
    private OrderInfo order;
    private Integer track;

    @Before
    public void setUp() {
        order = new OrderInfo();
        order
                .setFirstName("Василиса")
                .setLastName("Премудрая")
                .setAddress("Болото Зачарованное, дом 8")
                .setMetroStation("Царев-град")
                .setPhone("+7 (999) 321-45-67")
                .setRenTime(25)
                .setDeliveryDate("2025-12-02")
                .setComment("Привезти к полуночи, иначе превращусь в лягушку!");
    }

    public CreateOrderTests(String colorDescription) {
        if (colorDescription.equals("(нет цвета)")) {
            this.scooterColors = List.of();
        } else {
            this.scooterColors = Arrays.asList(colorDescription.split(",\\s*"));
        }
    }

    @Parameterized.Parameters(name = "Создание заказа самоката (цвет: {0})")
    public static Collection<Object[]> data() {
        return Arrays.asList(
                new Object[]{"BLACK, GREY"},
                new Object[]{"BLACK"},
                new Object[]{"GREY"},
                new Object[]{"(нет цвета)"}
        );
    }

    @Test  // Убрана дублирующая аннотация
    public void createOrderWithDifferentScooterColorTest() {
        order.setColor(scooterColors.toArray(new String[0]));


        ValidatableResponse response = orderSteps
                .createOrder(order)
                .statusCode(HttpStatus.SC_CREATED)
                .body("track", notNullValue());


        track = response.extract().body().path("track");
    }

    @After
    public void tearDown() {
        if (track != null) {
            order.setTrack(track);
            orderSteps.cancelOrder(order);
            System.out.println("Заказ удалён. Track: " + track);
        } else {
            System.err.println("TRACK не найден. Удаление заказа пропущено.");
        }
    }
}