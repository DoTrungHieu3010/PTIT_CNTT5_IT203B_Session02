package Ex04;

public class Main {
    public static void main(String[] args) {

        List<User> users = new ArrayList<>();
        users.add(new User("An"));
        users.add(new User("Binh"));
        users.add(new User("Cuong"));

        Function<User, String> getUsername = User::getUsername;

        Consumer<String> print = System.out::println;

        Supplier<User> createUser = User::new;

        for (User u : users) {
            print.accept(getUsername.apply(u));
        }

        User newUser = createUser.get();
        print.accept(newUser.getUsername());
    }
}
