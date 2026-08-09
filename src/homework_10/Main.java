package homework_10;

/**
 * Задача 1:
 * Создать класс для описания пользователя системы. Переопределить в классе методы
 * toString,hashcode и equals. Создать несколько экземпляров класса с одним и тем же
 * значением полей и сравнить с помощью метода equals
 */
public class Main {
    public static void main(String[] args) {
        User user1 = new User("Nik", "nik@mail.ru", 20);
        User user2 = new User("Nik", "nik@mail.ru", 20);
        User user3 = new User("Nikita", "nikita@gmail.com", 21);
        System.out.println(user1);
        System.out.println(user1.hashCode());
        System.out.println(user1.equals(user2));
        System.out.println(user3);
        System.out.println(user3.hashCode());
        System.out.println(user3.equals(user2));
    }
}
