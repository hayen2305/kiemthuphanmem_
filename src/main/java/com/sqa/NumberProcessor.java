package com.sqa;

public class NumberProcessor {
    public int sumPositiveEvens(int[] numbers) {
        if (numbers == null) {
            return 0;
        }
        int sum = 0;
        for (int num : numbers) {
            if (num > 0 && num % 2 == 0) {
                sum += num;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        NumberProcessor np = new NumberProcessor();
        System.out.println("Ket qua chay thu: " + np.sumPositiveEvens(new int[]{1, 2, -4, 6}));
    }
}