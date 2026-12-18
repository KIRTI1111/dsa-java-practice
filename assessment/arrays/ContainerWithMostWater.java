package arrays;

public class ContainerWithMostWater {

    public static void main(String[] args) {

        int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        int left = 0;
        int right = height.length - 1;

        int area = 0;
        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int currentArea = width * minHeight;
            if (currentArea > area) {
                area = currentArea;
            }
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println(area);
    }

}
