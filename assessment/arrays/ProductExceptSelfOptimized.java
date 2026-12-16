package arrays;

import java.util.Arrays;

public class ProductExceptSelfOptimized {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4 };

        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];

        int product = 1;

        for (int i = 0; i < nums.length; i++) {
            product *= nums[i];
            prefix[i] = product;
        }
        System.out.println(Arrays.toString(prefix));

        product = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            product *= nums[i];
            suffix[i] = product;
        }
        System.out.println(Arrays.toString(suffix));

        int[] result = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                result[i] = suffix[i + 1];
            } else if (i == nums.length - 1) {
                result[i] = prefix[i - 1];
            } else {
                result[i] = prefix[i - 1] * suffix[i + 1];
            }
        }

        System.out.println(Arrays.toString(result));

    }
}
