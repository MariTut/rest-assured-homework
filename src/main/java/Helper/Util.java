package Helper;

import com.github.javafaker.Faker;

public class Util {
    static Faker faker = new Faker();
    public static String mail, newMail;

    static {
        mail = faker.internet().emailAddress();
        newMail = "m" + faker.internet().emailAddress();
    }

}
