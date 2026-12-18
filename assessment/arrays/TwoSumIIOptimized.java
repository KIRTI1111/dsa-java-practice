package arrays;

public class TwoSumIIOptimized {
    public static void main(String[] args) {
        int[] numbers = { 1, 3, 4, 6, 8, 10 };
        int target = 14;
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (target == sum) {
                System.out.println((left + 1) + ", " + (right + 1));
                break;
            } else if (target > sum) {
                left++;
            } else {
                right--;
            }
        }
    }
}
