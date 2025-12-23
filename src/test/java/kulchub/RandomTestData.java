package kulchub;

import com.github.javafaker.Faker;

import java.util.Locale;


public class RandomTestData {
     Faker faker = new Faker(new Locale("en"));
     String firstName = faker.name().firstName();
     String lastName = faker.name().lastName();
     String userEmail = faker.internet().safeEmailAddress();
     String currentAddress = faker.address().fullAddress();
     String permanentAddress = faker.address().fullAddress();

}
