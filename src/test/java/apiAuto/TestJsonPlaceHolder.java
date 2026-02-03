package apiAuto;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import static io.restassured.RestAssured.given;
/*  MEMBUAT REQUEST API DENGAN RESTASSURED dam sebagai library utama,
  TestNG sebagai frameworknya, dan Json untuk membentuk Request sebagai bodynya
 */
public class TestJsonPlaceHolder {

    @Test
    public void testGetUser(){
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
                given()
                        .when()
                        .get("users/1")
                        // when itu hit , get adalah request method nya
                        .then()
                        .log()
                        .all()
                .assertThat().statusCode(200)
                .assertThat().body("name", Matchers.equalTo("Leanne Graham"))
                .assertThat().body("username", Matchers.equalTo("Bret"));
    }
    @Test
    public void testGetListUser(){
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        given()
                .when()
                .get("users")
                .then()
                .log()
                .all();
    }

    @Test
    public void testPostCreateUser(){
        String tittle = "Refi";
        String body = "Sanjaya";
        int userId = 1;

        JSONObject bodyObj = new JSONObject(); // memanggil dependency yg sudah di set yaitu JSONObject

        bodyObj.put("tittle", tittle);
        bodyObj.put("body", body);
        bodyObj.put("userId", userId);

        RestAssured.given() // set request
                .header("Content-type", "application/json; charset=UTF-8")
                // header autentikasi untuk POst
                .body(bodyObj.toString()) // merubah bodyobject ke string
                .when() // hit endpoint
                .post("https://jsonplaceholder.typicode.com/posts")
                // // when itu hit , Post adalah request method nya untuk menambahkan user tambahkan url/endpointnya
                .then()
                .log()
                .all()
                // then itu validasi, log dan all adalah untuk mencetak hasil ke console
                .assertThat().statusCode(201)
                .assertThat().body("tittle", Matchers.equalTo(tittle)) // memvalidasi isi body
                .assertThat().body("userId", Matchers.equalTo(userId)); // memvalidasi isi body
    }
}
