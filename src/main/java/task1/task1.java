package task1;

import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n1 = scan.nextInt();
        int m1 = scan.nextInt();
        int n2 = scan.nextInt();
        int m2 = scan.nextInt();

        String path1 = SpinList(n1,m1);
        String path2 = SpinList(n2,m2);

        System.out.println(path1 + path2);
    }
    public static String SpinList(int n, int m) {
       int[] arr = new int[n];
       for (int i = 0; i < n; i++) {
           arr[i] = i + 1;
       }
       String path = "";
       int current = 0;

       while (true) {
           path = path + arr[current];
           int next = current + (m - 1);
           while (next >= n) {
               next = next - n;
           }
           current = next;
           if (current == 0) {
               break;
           }
       }
       return path;
   }
}
