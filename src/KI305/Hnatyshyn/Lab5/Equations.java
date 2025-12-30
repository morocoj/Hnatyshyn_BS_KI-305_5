package KI305.Hnatyshyn.Lab5;

import java.io.*;
import java.util.Scanner;

public class Equations {
    private double result;

    // Метод обчислення виразу y = ctg(x) / sin(7x - 1)
    public void calculate(int x) throws CalcException {
        double radX = Math.toRadians(x);
        double radDenominator = Math.toRadians(7 * x - 1);

        try {
            double ctgX = 1.0 / Math.tan(radX);
            double sinX = Math.sin(radDenominator);

            // Перевірка: чи не дорівнює знаменник нулю
            if (Math.abs(sinX) < 1e-9) {
                throw new CalcException("Знаменник sin(7x-1) дорівнює нулю.");
            }
            // Перевірка: чи існує котангенс
            if (Math.abs(Math.tan(radX)) < 1e-9) {
                throw new CalcException("ctg(x) не існує (tg(x) = 0).");
            }

            result = ctgX / sinX;

        } catch (ArithmeticException ex) {
            if (ex instanceof CalcException) {
                throw ex;
            }
            throw new CalcException("Невідома помилка при обчисленні.");
        }
    }

    // Метод запису у текстовий файл
    public void writeResTxt(String fName) throws FileNotFoundException {
        try (PrintWriter f = new PrintWriter(fName)) {
            f.printf(java.util.Locale.US, "%f", result);
        }
    }

    // Метод читання з текстового файлу
    public void readResTxt(String fName) throws FileNotFoundException {
        File f = new File(fName);
        if (f.exists()) {
            try (Scanner s = new Scanner(f)) {
                s.useLocale(java.util.Locale.US);
                if (s.hasNextDouble()) {
                    result = s.nextDouble();
                }
            }
        } else {
            throw new FileNotFoundException("Файл " + fName + " не знайдено.");
        }
    }

    // Метод запису у бінарний файл
    public void writeResBin(String fName) throws IOException {
        try (DataOutputStream f = new DataOutputStream(new FileOutputStream(fName))) {
            f.writeDouble(result);
        }
    }

    // Метод читання з бінарного файлу
    public void readResBin(String fName) throws IOException {
        try (DataInputStream f = new DataInputStream(new FileInputStream(fName))) {
            result = f.readDouble();
        }
    }

    // Метод, щоб отримати результат
    public double getResult() {
        return result;
    }
}