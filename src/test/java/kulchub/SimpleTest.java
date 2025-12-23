package kulchub;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import kulchub.data.Language;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.List;
import java.util.stream.Stream;

import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;


public class SimpleTest {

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

    @ValueSource(strings = {
            "Alex Dmitr", "Oleg Egorov"
    })
    @ParameterizedTest(name = "Ввод имени пользователя {0}")
    void enteringName(String name) {
        $("#userName").setValue(name);
        $("#submit").click();
        $("#output #name").shouldHave(Condition.text(name));

    }


    @CsvSource(value = {
            "Alex Dmitr, alex@dmitr.com",
            "Oleg Egorov, oleg@egorov.com"
    })
    @ParameterizedTest(name = "Ввод имени пользователя {0}  и эл.адреса {1}")
    void enteringFullName(String name, String userEmail) {
        $("#userName").setValue(name);
        $("#userEmail").setValue(userEmail);
        $("#submit").click();
        $("#output #name").shouldHave(Condition.text(name));
        $("#output #email").shouldHave(Condition.text(userEmail));
    }

    @CsvFileSource(resources = "/test_data/enteringFullData.csv")
    @ParameterizedTest(name = "Ввод данных имени пользователя {0},эл.адреса {1} Физических адресов{2},{3} ")
    void enteringFullData(String name, String userEmail, String currentAddress, String permanentAddress) {
        $("#userName").setValue(name);
        $("#userEmail").setValue(userEmail);
        $("#currentAddress").setValue(currentAddress);
        $("#permanentAddress").setValue(permanentAddress);
        $("#submit").click();
        $("#output #name").shouldHave(Condition.text(name));
        $("#output #email").shouldHave(Condition.text(userEmail));
        $("#output #currentAddress").shouldHave(Condition.text(currentAddress));
        $("#output #permanentAddress").shouldHave(Condition.text(permanentAddress));

    }


    static Stream<Arguments> enteringFullDataWithMethodSourse() {
        return Stream.of(
                Arguments.of(
                        "Alex Dmitr",
                        "alex@dmitr.com",
                        "Some street 1",
                        "Some street 1"
                ),
                Arguments.of(
                        "Oleg Egorov",
                        "oleg@egorov.com",
                        "Another street 2",
                        "Another street 2"
                )
        );
    }
    @MethodSource
    @ParameterizedTest
    void enteringFullDataWithMethodSourse(String name, String userEmail, String currentAddress, String permanentAddress) {
        $("#userName").setValue(name);
        $("#userEmail").setValue(userEmail);
        $("#currentAddress").setValue(currentAddress);
        $("#permanentAddress").setValue(permanentAddress);
        $("#submit").click();
        $("#output #name").shouldHave(Condition.text(name));
        $("#output #email").shouldHave(Condition.text(userEmail));
        $("#output #currentAddress").shouldHave(Condition.text(currentAddress));
        $("#output #permanentAddress").shouldHave(Condition.text(permanentAddress));
    }



}
