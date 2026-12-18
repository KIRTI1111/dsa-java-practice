package arrays;

public class TwoSumII {

    public static void main(String[] args) {
        int[] numbers = { 1, 3, 4, 6, 8, 10 };
        int target = 14;
        int index1 = 0;
        int index2 = 0;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (target == numbers[i] + numbers[j]) {
                    index1 = i + 1;
                    index2 = j + 1;
                    System.out.println(index1 + ", " + index2);
                    return;
                }
            }
        }

    }

}
