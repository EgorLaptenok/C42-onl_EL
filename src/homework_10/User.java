package homework_10;

import java.util.Objects;

public class User {
    private String userName;
    private String email;
    private int age;

    public User(String userName, String email, int age) {
        this.userName = userName;
        this.email = email;
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" + "\n" +
                "\tuserName: " + userName + "\n" +
                "\temail: " + email + "\n" +
                "\tage: " + age + "\n"
                + "}";
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, email, age);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User other = (User) obj;
        boolean userNameEquals = (this.userName == null && other.userName == null)
                || (this.userName != null && this.userName.equals(other.userName));
        boolean emailEquals = (this.email == null && other.email == null)
                || (this.email != null && this.email.equals(other.email));
        return this.age == other.age && userNameEquals && emailEquals;
    }
}
