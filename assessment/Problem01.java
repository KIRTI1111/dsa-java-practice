import java.util.Arrays;

public class Problem01 {

    public static void main(String[] args) {
        int[] nums = { 3, -2, 5, -1 };
        int sum = 0;
        int[] prefixSum = new int[nums.length];
        int maxSum = prefixSum[0];
        int index = -1;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            System.out.println(sum);
            prefixSum[i] = sum;
        }
        System.out.println(Arrays.toString(prefixSum));
        for (int j = 0; j < prefixSum.length; j++) {
            if (maxSum < prefixSum[j]) {
                maxSum = prefixSum[j];
                index = j;
            }
        }
        System.out.println(maxSum + " at index " + index);
        int[] maxElements = new int[index + 1];
        for (int i = 0; i <= index; i++) {
            maxElements[i] = nums[i];
        }
        System.out.println(Arrays.toString(maxElements));

    }

}
