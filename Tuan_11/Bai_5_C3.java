package Tuan_10;

import java.util.*;

public class Bai_5_C3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }
        int m = sc.nextInt();
        List<Integer> b = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            b.add(sc.nextInt());
        }

        int min = Collections.min(b);
        int[] count = new int[101];
        for (int x : b) {
            count[x - min]++;
        }
        for (int x : a) {
            if (x >= min && x <= min + 100) {
                count[x - min]--;
            }
        }
        for (int i = 0; i <= 100; i++) {
            if (count[i] > 0) {
                System.out.print((i + min) + " ");
            }
        }
    }
}