import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println(1);

//        Основні примітиви даних
        int num1 = 15;
        double num2 = 1.1;
        boolean isOpened = false;
        char dote = '.';

//        Посилальні типи даних
        String message = "Hello World!";

//        String[] names = new String[5];
        String[] names = new String[]{"Artur", "Maksym", "Oleg", "Artem", "Mark"};

//        for (int i = 0; i < names.length; i++) {
//            System.out.println((i + 1) + Character.toString(dote) + names[i]);
//        }

        List<String> words = new ArrayList<>(List.of("pig", "horse", "cow"));
//        List<String> words = List.of("cat", "dog", "fish");

        words.add(0,"fox");
        words.set(1, "cat");
        words.remove(3);

//        System.out.println(words.get(2));
//        System.out.println(words.size());
//        System.out.println(words);

//        if (isOpened) {
//            System.out.println("Welcome!");
//        } else {
//            System.out.println("It`s closed!");
//        }

//        Рядки з числом не порівнюються
//        if ("green" == 45) {
//
//        }

//        Щоб порівнювати рядки і об'єкти, можна використовувати метод equals()
        String word1 = "Hello";
        String word2 = "hello";

//        if (word1.equals(word2)) {
//
//        }

//        System.out.println(word1.equals(word2));
//        System.out.println(word1.equalsIgnoreCase(word2));

        int counter = 0;

//        while (counter < 5) {
//            counter++;
//
//            System.out.println(counter);
//        }

//        Зчитувач даних користувача
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть текст: ");
        String wroteText = scanner.nextLine();
//        System.out.println("Ви ввели: " + wroteText);
        System.out.printf("Ви ввели: %s\n", wroteText);

        scanner.close();
    }
}
