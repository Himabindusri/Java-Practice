package ARRAY;

import java.util.ArrayList;
import java.util.Scanner;

public class MaxEleArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        while(sc.hasNextInt()) {
            list.add(sc.nextInt());
        }
        int max = Integer.MIN_VALUE;
        for(int num :list) {
            if(num>max) {
                max =num;
            }

        }
        System.out.println(max);



    }
}

