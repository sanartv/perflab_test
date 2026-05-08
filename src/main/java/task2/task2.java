package task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        try {
            Scanner scan = new Scanner(new File("ellipse.txt"));

            double x0 = scan.nextDouble();
            double y0 = scan.nextDouble();
            double rh = scan.nextDouble();
            double rv = scan.nextDouble();

            Scanner scan1 = new Scanner(new File("points.txt"));

            while (scan1.hasNextDouble()) {
                double x = scan1.nextDouble();
                double y = scan1.nextDouble();

                double res = Math.pow(x - x0, 2) / Math.pow(rh, 2) + Math.pow(y - y0, 2) / Math.pow(rv, 2);

                if(Math.abs(res - 1) < 1e-9) {
                    System.out.println(0);
                } else if (res < 1) {
                    System.out.println(1);
                } else {
                    System.out.println(2);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден.");
        }
    }
}
