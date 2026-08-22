package two_pointers;

/**
 * 3. CONTAINER WITH MOST WATER
 */
public class ContainerWithMostWater {

    // BASIC: check every pair of lines -> O(n^2) time
    public int maxAreaBasic(int[] height) {
        int maxArea = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int area = Math.min(height[i], height[j]) * (j - i);
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }

    // ADVANCED: two pointers, but move the pointer arbitrarily (not always the shorter) -> still O(n) but less optimal reasoning
    public int maxAreaAdvanced(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, area);
            // move both, less principled than "always move the shorter" but still converges
            if (height[left] < height[right]) left++;
            else right--;
        }
        return maxArea;
    }

    // OPTIMAL: two pointers always moving the shorter line inward -> O(n) time, O(1) space
    public int maxAreaOptimal(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            int currentHeight = Math.min(height[left], height[right]);
            int width = right - left;
            maxArea = Math.max(maxArea, currentHeight * width);
            // moving the taller line can never increase area (width shrinks, height capped by shorter one)
            // so we ALWAYS move the shorter line, hoping to find a taller one
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
