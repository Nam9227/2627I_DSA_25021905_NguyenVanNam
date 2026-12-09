package Tuan_10;

import java.util.*;

public class Bai_4 {
    public static void dem(List<Integer> a, int k)
    {
        Set<Integer> b = new HashSet<>(a);
        int d=0;
        for (int i : a)
            if (b.contains(i+k))
                d++;
        System.out.println(d);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        List<Integer> a=new ArrayList<Integer>();
        for(int i=1;i<=n;i++){
            a.add(sc.nextInt());
        }
        dem(a,k);
    }
}
