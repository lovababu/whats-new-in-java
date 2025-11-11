import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String menu = """
                1. SignUp
                2. SignIn
                3. Post Message
                4. Delete Message
                5. List Messages
                6. Exit
                """;

        System.out.println(menu);
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        System.out.println("Choice Selected: " + choice);
    }
}
