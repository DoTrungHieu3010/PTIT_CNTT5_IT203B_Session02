package Ex03;

public class Main {
    public static void main(String[] args) {
        Authenticatable user = () -> "123456";
        System.out.println(user.isAuthenticated());
        System.out.println(Authenticatable.encrypt(user.getPassword()));
    }
}
