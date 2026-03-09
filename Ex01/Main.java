package Ex01;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        // Supplier: tạo user mặc định
        Supplier<User> createUser = () -> new User("guest", "USER");
        User user = createUser.get();

        // Predicate: kiểm tra có phải admin không
        Predicate<User> isAdmin = u -> u.getRole().equals("ADMIN");

        // Function: chuyển User thành string username
        Function<User, String> getUsername = u -> u.getUsername();

        // Consumer: in thông tin user
        Consumer<User> printUser = u -> System.out.println("User info: " + u);

        // Sử dụng các Functional Interface
        printUser.accept(user);
        System.out.println("Username: " + getUsername.apply(user));
        System.out.println("Is Admin: " + isAdmin.test(user));
    }
}
