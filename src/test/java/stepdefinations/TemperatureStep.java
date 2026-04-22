package stepdefinations;

import base.BaseTest;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import services.TemperatureService;
import utils.XmlModifier;
import utils.XmlReader;

import static org.hamcrest.Matchers.*;

public class TemperatureStep extends BaseTest {

    String xml;
    Response response;
    TemperatureService service;

    @Given("I prepare SOAP request with temperature {int}")
    public void prepareRequest(int temp) throws Exception {

        service = new TemperatureService(request);

        xml = XmlReader.readXml("src/test/resources/xml/celsiusToFahrenheit.xml");
        xml = XmlModifier.update(xml, "${temp}", String.valueOf(temp));
    }

    @When("I send request to CelsiusToFahrenheit API")
    public void sendRequest() {

        response = service.convertCelsiusToFahrenheit(xml);
        response.prettyPrint();
    }

    @Then("I should get Fahrenheit value as {int}")
    public void validateResponse(int expected) {

        response.then()
                .statusCode(200)
                .body("**.find { it.name() == 'CelsiusToFahrenheitResult' }.text()",
                        equalTo(String.valueOf(expected)));
    }
}