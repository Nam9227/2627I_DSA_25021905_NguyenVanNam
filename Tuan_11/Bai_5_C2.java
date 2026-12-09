package Tuan_10;

import java.util.*;

public class Bai_5_C2 {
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
        int i=0, j=0;
        Collections.sort(a);
        Collections.sort(b);
        List<Integer> c = new ArrayList<>();
        while (i < n && j < m) {
            if (a.get(i) == b.get(j)) {
                i++;
                j++;
            } else if (a.get(i) < b.get(j) && i < n - 1) i++;
            else {
                c.add(b.get(j));
                j++;
            }
        }
        for (int K : c){
            System.out.print(K + " ");
        }
    }
}
