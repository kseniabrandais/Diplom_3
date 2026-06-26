package service;

import model.User;
import utils.RandomGenerator;

public class UserGenerator {
    public static User randomUser() {
        return new User(RandomGenerator.randomString(8) + "@yandex.ru", RandomGenerator.randomString(7), RandomGenerator.randomString(6));
    }
}
