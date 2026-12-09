package Tuan_10;

import java.util.*;

public class Bai_5_C1 {
    public static List<Integer> lmviec(List<Integer>a,List<Integer>b)
    {
        Map<Integer, Integer> c = new HashMap<>();
        for(int i: b)
            c.put(i, c.getOrDefault(i, 0) + 1);
        List<Integer> res = new ArrayList<>();
        for(int i: a)
            c.put(i, c.get(i) - 1);
        List<Integer> d = new ArrayList<>();
        for(Map.Entry<Integer, Integer> i: c.entrySet())
        {
            if(i.getValue() > 0)
                d.add(i.getKey());
        }
        d.sort(null);
        return d;
    }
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
        List<Integer> kq=lmviec(a, b);
        for(int i: kq)
            System.out.print(i + " ");
    }
}
