import Info.OrderInfo;
import Statik.Constants;
import Steps.OrderSteps;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.apache.http.HttpStatus;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.notNullValue;

public class FetchOrdersTest {

    private final OrderSteps orderSteps = new OrderSteps();
    private OrderInfo order;

    @Before
    public void setUp() {
        Constants.setupRestAssured();

        // Создаём объект заказа
        order = new OrderInfo();
    }

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверка наличия списка заказов в ответе")
    public void shouldFetchOrdersListSuccessfully() {
        orderSteps
                .getOrderList(order)
                .statusCode(HttpStatus.SC_OK)
                .body("orders", notNullValue());
    }
}