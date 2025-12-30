package KI305.Hnatyshyn.Lab5;

import java.io.*;
import java.util.Scanner;

public class EquationsApp {
    public static void main(String[] args) {
        Equations eq = new Equations();
        Scanner in = new Scanner(System.in);

        try {
            System.out.print("Введіть X: ");
            int x = in.nextInt();

            // Обчислюємо
            eq.calculate(x);
            System.out.println("Результат обчислень: " + eq.getResult());

            // Робота з текстовим файлом
            eq.writeResTxt("text_result.txt");
            eq.readResTxt("text_result.txt");
            System.out.println("Результат з TXT файлу: " + eq.getResult());

            // Робота з бінарним файлом
            eq.writeResBin("bin_result.bin");
            eq.readResBin("bin_result.bin");
            System.out.println("Результат з BIN файлу: " + eq.getResult());

        } catch (CalcException ex) {
            System.out.println(ex.getMessage());
        } catch (FileNotFoundException ex) {
            System.out.println("Проблема з файлом: " + ex.getMessage());
        } catch (IOException ex) {
            System.out.println("Помилка вводу/виводу: " + ex.getMessage());
        }
    }
}