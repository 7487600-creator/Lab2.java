import java.util.Random;
import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        // інфа про студента (англійські 'i' для консолі)
        System.out.println("Розробник: Ремiнний Олексiй, група Бст-F2-25-1-ПI\n");

        // --- завдання 1 ---
        System.out.println("--- ЗАВДАННЯ 1 ---");
        Random random = new Random();
        
        // генеруємо 5-значне число
        int number = 10000 + random.nextInt(90000); 
        String numStr = String.valueOf(number); 
        System.out.println("Початкове число: " + numStr);

        char[] digits = numStr.toCharArray();
        
        // непарні +1, дев'ятку міняємо на нуль
        for (int i = 0; i < digits.length; i++) {
            int digit = Character.getNumericValue(digits[i]);
            if (digit % 2 != 0) { 
                if (digit == 9) {
                    digits[i] = '0';
                } else {
                    digits[i] = Character.forDigit(digit + 1, 10);
                }
            }
        }
        
        // міняємо першу і останню цифри місцями
        if (digits.length > 1) {
            char temp = digits[0];
            digits[0] = digits[digits.length - 1];
            digits[digits.length - 1] = temp;
        }

        String resultNumStr = new String(digits);
        System.out.println("Число пiсля обробки: " + resultNumStr + "\n");


        // --- завдання 2 ---
        System.out.println("--- ЗАВДАННЯ 2 ---");
        
        // наш текст
        String text = "Сонце свiтить яскраво. Програмування на Java - це дуже цiкаво та корисно!";
        System.out.println("Текст до обробки:\n" + text + "\n");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введiть набiр символiв (закiнчення слова): ");
        String ending = scanner.nextLine();
        System.out.print("Введiть слово для вставки: ");
        String insertWord = scanner.nextLine();

        System.out.println("\nВхiднi параметри:");
        System.out.println("Закiнчення: '" + ending + "'");
        System.out.println("Слово для вставки: '" + insertWord + "'\n");

        // ділимо текст на окремі слова
        String[] words = text.split(" ");
        StringBuilder resultText = new StringBuilder();

        for (String word : words) {
            resultText.append(word);
            
            // прибираємо коми і крапки, щоб нормально перевірити закінчення
            String cleanWord = word.replaceAll("[^а-яА-Яa-zA-ZiIїЇєЄґҐ]", "");
            
            // вставляємо слово, якщо закінчення збігається
            if (cleanWord.endsWith(ending) && !cleanWord.isEmpty()) {
                resultText.append(" ").append(insertWord);
            }
            resultText.append(" ");
        }

        System.out.println("Текст пiсля обробки:\n" + resultText.toString().trim());
        scanner.close();
    }
}