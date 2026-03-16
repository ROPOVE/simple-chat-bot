package bot;

import java.util.Scanner;

public class SimpleBot {

    final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        greet();
        remindName();
        guessAge();
        count();
        test();
        end();
    }

    static void greet() {
        String assistantName = "RobBot";
        String birthYear = "2026";

        System.out.println("Hello! My name is " + assistantName + ".");
        System.out.println("I was created in " + birthYear + ".");
        System.out.println("Please, remind me your name:");
    }

    static void remindName() {

        String name = scanner.nextLine();

        System.out.println("What a great name you have, " + name + "!");
        System.out.println();

    }

    static void guessAge() {

        System.out.println("Let me guess your age.");
        System.out.println("Enter the remainders of dividing your age by 3, 5 and 7 (example: 2 5 1):");
        System.out.println();
        int rem3 = scanner.nextInt();
        int rem5 = scanner.nextInt();
        int rem7 = scanner.nextInt();

        int age = (rem3 * 70 + rem5 * 21 + rem7 * 15) % 105;

        System.out.println("Your age is " + age + ", that's a good time to start programming!");
        System.out.println();
    }

    static void count() {

        System.out.println("Now I will prove to you that I can count to any number you want.");
        System.out.println("Tell me the number up to which you want me to count:");

        int num = scanner.nextInt();

        for (int i = 0; i <= num; i++) {
            System.out.println(i + "!");
        }

        System.out.println("I'm done, amazing work!");
        System.out.println();

    }

    static void test() {

        System.out.println("Let's test your programming knowledge.");
        System.out.println("At what time of day should breakfast be eaten?");
        System.out.println("1. In the morning.");
        System.out.println("2. At noon.");
        System.out.println("3. In the afternoon.");
        System.out.println("4. In the evening.");
        System.out.println("Write the number of the correct answer:");

        int answer = scanner.nextInt();

        while (answer != 1) {
            System.out.println("Please, try again.");
            answer = scanner.nextInt();
        }

    }

    static void end() {

        System.out.println();
        System.out.println("Congratulations, have a nice day!");

    }
}
