package homework_13;

public class AuthValidator {
    public static boolean validate(String login, String password, String confirmPassword)
            throws WrongLoginException, WrongPasswordException {
        if (login == null || login.length() >= 20 || login.contains(" ")) {
            throw new WrongLoginException("Логин должен быть меньше 20 символов и не должен содержать пробелы.");
        }

        if (password == null || password.length() >= 20 || password.contains(" ")) {
            throw new WrongPasswordException("Пароль должен быть меньше 20 символов и не должен содержать пробелы.");
        }

        if (!hasDigit(password)) {
            throw new WrongPasswordException("Пароль должен содержать хотя бы одну цифру.");
        }

        if (!password.equals(confirmPassword)) {
            throw new WrongPasswordException("Пароли password и confirmPassword не совпадают.");
        }
        return true;
    }

    private static boolean hasDigit(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }
}
