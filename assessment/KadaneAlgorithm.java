import java.util.Arrays;

public class KadaneAlgorithm {
    public static void main(String[] args) {
        int[] nums = { -3, -2, -5 };

        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        // Elements involved in max sum
        int currentStart = 0;
        int start = 0;
        int end = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (sum > maxSum) {
                maxSum = sum;
                start = currentStart;
                end = i;
            }
            if (sum < 0) {
                sum = 0;
                currentStart = i + 1;
            }
        }
        System.out.println(maxSum);

        int[] result = Arrays.copyOfRange(nums, start, end + 1);
        System.out.println(Arrays.toString(result));

    }
}
