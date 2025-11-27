import Info.CourierInfo;
import Statik.Constants;
import Steps.CourierSteps;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;

public class CreateCourierTests {
    private CourierSteps courierSteps = new CourierSteps();
    private CourierInfo courier;

    @Before
    public void setUp() {
        Constants.setupRestAssured();

        // Создаём курьера с рандомными данными
        courier = new CourierInfo();
        courier
                .assignLogin(RandomStringUtils.randomAlphanumeric(10))
                .updatePassword(RandomStringUtils.randomAlphanumeric(11));
    }

    @Test
    @DisplayName("Проверка на создание курьера")
    @Description("Позитивный тест на создание курьера с заполненными полями")
    public void shouldCreateCourierTest() {
        courierSteps
                .createCourier(courier)
                .statusCode(HttpStatus.SC_CREATED)
                .body("ok", is(true));
    }

    @Test
    @DisplayName("Контроль уникальности логина при регистрации курьера")
    @Description("Негативный сценарий: система должна отклонить создание курьера, если логин уже занят")

    public void impossibleCreateIdenticalCouriersTest() {
        courierSteps
                .createCourier(courier)
                .statusCode(HttpStatus.SC_CREATED)
                .body("ok", is(true));
        courierSteps
                .createCourier(courier)
                .statusCode(HttpStatus.SC_CONFLICT)
                .body("message", equalTo("Этот логин уже используется."));
    }

    @Test
    @DisplayName("Проверка отсутствия возможности регистрации курьера без логин")
    @Description("Негативный тест на невозможность создания курьера без обязательного поля логин")
    public void shouldNotCreateCourierWithoutLogin() {
        courier.assignLogin("");
        courierSteps
                .createCourier(courier)
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Проверка отсутствия возможности регистрации курьера без пароля")
    @Description("Негативный сценарий: система должна отклонить создание учётной записи курьера при пустом поле «пароль»")

    public void shouldNotCreateCourierWithoutPassword() {
        courier.updatePassword("");
        courierSteps
                .createCourier(courier)
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Проверка на создание курьера без  логина и пароля")
    @Description("Негативный тест на невозможность создания курьера без  обязательных полей логин и пароль")
    public void shouldNotCreateCourierWithEmptyFields() {
        courier.updatePassword("");
        courier.assignLogin("");
        courierSteps
                .createCourier(courier)
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @After
    public void tearDown() {
        ValidatableResponse loginResponse = courierSteps.loginCourier(courier);
        if (loginResponse.extract().statusCode() == HttpStatus.SC_OK) {
            Integer id = loginResponse.extract().body().path("id");
            if (id != null) {
                courier.specifyId(id);
                courierSteps.deleteCourier(courier);
            } else {
                System.err.println("ID не найден в ответе авторизации. Удаление курьера пропущено.");
            }
        } else {
            System.err.println("Курьер не был создан. Статус: " + loginResponse.extract().statusCode());
        }
    }
}
