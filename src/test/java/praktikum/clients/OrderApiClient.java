package praktikum.clients;

import io.restassured.response.Response;
import praktikum.models.IngredientsIds;

import static io.restassured.RestAssured.given;

public class OrderApiClient extends BaseApiClient {

    private static final String ORDERS = "/api/orders";
    private static final String INGREDIENTS = "/api/ingredients";

    public Response getIngredients() {
        return given()
                .spec(getBaseSpec())
                .when()
                .get(INGREDIENTS);
    }

    public Response createOrder(String token, IngredientsIds ingredients) {
        return given()
                .spec(getBaseSpec())
                .header("Authorization", token)
                .body(ingredients)
                .when()
                .post(ORDERS);
    }

    public Response createOrderWithoutAuth(IngredientsIds ingredients) {
        return given()
                .spec(getBaseSpec())
                .body(ingredients)
                .when()
                .post(ORDERS);
    }

    public Response getUserOrders(String token) {
        return given()
                .spec(getBaseSpec())
                .header("Authorization", token)
                .when()
                .get(ORDERS);
    }

    public Response getUserOrdersWithoutAuth() {
        return given()
                .spec(getBaseSpec())
                .when()
                .get(ORDERS);
    }
}