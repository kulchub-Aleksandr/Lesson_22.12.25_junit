package kulchub;


import com.codeborne.selenide.Configuration;
import kulchub.pages.TextBoxRegistrationPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;


public class TextBoxRegistrationWithPageObjectsTests {

    @BeforeEach
    void setUp() {
        open("https://demoqa.com/text-box");
        //Configuration.browserSize = "1920x1080";
        //Configuration.baseUrl = "https://demoqa.com";
        //Configuration.pageLoadStrategy = "eager";
        //Configuration.holdBrowserOpen = true;
        //Configuration.timeout = 10000; // default 4000
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");
    }

    TextBoxRegistrationPage textBoxRegistrationPage = new TextBoxRegistrationPage();
    //RandomTestData randomTestData = new RandomTestData();

    static Stream<Arguments> enteringFullDataWithMethodSourse() {
        RandomTestData randomTestData = new RandomTestData();
        RandomTestData randomTestData2 = new RandomTestData();
        return Stream.of(
                Arguments.of(

                        randomTestData.firstName,
                        randomTestData.lastName,
                        randomTestData.userEmail,
                        randomTestData.currentAddress,
                        randomTestData.permanentAddress
                ),
                Arguments.of(
                        randomTestData2.firstName,
                        randomTestData2.lastName,
                        randomTestData2.userEmail,
                        randomTestData2.currentAddress,
                        randomTestData2.permanentAddress
                )
        );
    }

    @MethodSource
    @ParameterizedTest(name = "Ввод данных имени пользователя {0},{1},эл.адреса {2} Физических адресов{3},{4} ")
    void enteringFullDataWithMethodSourse(String firstName, String lastName ,String userEmail, String currentAddress, String permanentAddress) {
        textBoxRegistrationPage.setFirstName(firstName + lastName)
                .setEmail(userEmail)
                .setCurrentAddress(currentAddress)
                .setPermanentAddress(permanentAddress)
                .setSubmit()
                .checkOutput("Name:", firstName + lastName)
                .checkOutput("Email:", userEmail)
                .checkOutput("Current Address :", currentAddress)
                .checkOutput("Permananet Address :", permanentAddress);
    }

    @Test
    void successfulRegistrationTest() {
        RandomTestData randomTestData = new RandomTestData();
        textBoxRegistrationPage
                .openPage()
                .removeBanner()
                .setFirstName(randomTestData.firstName + " " + randomTestData.lastName)
                .setEmail(randomTestData.userEmail)
                .setCurrentAddress(randomTestData.currentAddress)
                .setPermanentAddress(randomTestData.permanentAddress)
                .setSubmit()
                .checkOutput("Name:", randomTestData.firstName + " " + randomTestData.lastName)
                .checkOutput("Email:", randomTestData.userEmail)
                .checkOutput("Current Address :", randomTestData.currentAddress)
                .checkOutput("Permananet Address :", randomTestData.permanentAddress);
    }
}

