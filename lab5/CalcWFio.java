package KI_301.Hnidets.Lab5;

import java.io.*;
import java.util.Locale; // <<< ПОТРІБНИЙ ІМПОРТ
import java.util.Scanner;

/**
 * Клас {@code CalcWFio} реалізує методи читання та запису результатів обчислення
 * у текстовому та двійковому форматах.
 */
public class CalcWFio {

    // Методи writeResTxt та writeErrorTxt залишаються з явним UTF-8:
    
    public void writeResTxt(String fileName, double result) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName);
            OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
            PrintWriter fout = new PrintWriter(osw)) {
            fout.println(result);
        }
    }

    public void writeErrorTxt(String fileName, String errorMessage) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName);
            OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
            PrintWriter fout = new PrintWriter(osw)) {
            fout.println("Error: " + errorMessage);
        }
    }

    /**
     * Читає результат обчислення з текстового файлу, встановлюючи локаль США
     * для коректного розпізнавання десяткової крапки.
     *
     * @param fileName Ім'я текстового файлу.
     * @return Прочитаний результат у форматі {@code double}.
     * @throws IOException Якщо виникає помилка читання або файл містить нечислове значення.
     */
    public double readResTxt(String fileName) throws IOException {
        try (Scanner fin = new Scanner(new File(fileName), "UTF-8")) {
            fin.useLocale(Locale.US); 
            
            if (fin.hasNextDouble()) {
                return fin.nextDouble();
            } else {
                throw new IOException("Файл містить нечислове значення або помилку.");
            }
        }
    }

    
    public void writeResBin(String fileName, double result) throws IOException {
        try (DataOutputStream fout = new DataOutputStream(new FileOutputStream(fileName))) {
            fout.writeDouble(result);
        }
    }

    public double readResBin(String fileName) throws IOException {
        try (DataInputStream fin = new DataInputStream(new FileInputStream(fileName))) {
            return fin.readDouble();
        }
    }
}
