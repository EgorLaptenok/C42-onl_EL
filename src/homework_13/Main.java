package homework_13;

/**
 * Создать класс, в котором будет статический метод. Этот метод принимает на вход три
 * параметра: login, password, confirmPassword. Все поля имеют тип данных String. Длина
 * login должна быть меньше 20 символов и не должен содержать пробелы. Если login не
 * соответствует этим требованиям, необходимо выбросить WrongLoginException. Длина
 * password должна быть меньше 20 символов, не должен содержать пробелом и должен
 * содержать хотя бы одну цифру. Также password и confirmPassword должны быть равны.
 * Если password не соответствует этим требованиям, необходимо выбросить
 * WrongPasswordException. WrongPasswordException и WrongLoginException -
 * пользовательские классы исключения с двумя конструкторами – один по умолчанию,
 * второй принимает сообщение исключения и передает его в конструктор класса Exception.
 * Метод возвращает true, если значения верны, false в противном случае.
 */
public class Main {
    public static void main(String[] args) {

        // Тест 1: Все данные верны
        try {
            boolean result = AuthValidator.validate("my_login123", "pass123", "pass123");
            System.out.println("Результат проверки 1: " + result);
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("Ошибка теста 1: " + e.getMessage());
        }

        // Тест 2: Неверный логин (содержит пробел)
        try {
            AuthValidator.validate("my login", "pass123", "pass123");
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        // Тест 3: Неверный пароль (нет цифры)
        try {
            AuthValidator.validate("correctLogin", "justpassword", "justpassword");
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }
    }
}
