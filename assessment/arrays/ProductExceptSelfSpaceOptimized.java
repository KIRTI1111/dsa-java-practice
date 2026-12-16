package arrays;

import java.util.Arrays;

public class ProductExceptSelfSpaceOptimized {
    public static void main(String[] args) {
        int[] nums = { 2, 3, 5, 7 };
        int[] result = new int[nums.length];
        int product = 1;

        for (int i = 0; i < nums.length; i++) {
            result[i] = product;
            product *= nums[i];
        }
        System.out.println(Arrays.toString(result));

        product = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] *= product;
            product *= nums[i];
        }

        System.out.println(Arrays.toString(result));
    }
}
