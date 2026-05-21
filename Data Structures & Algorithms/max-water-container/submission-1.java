class Solution {
    public int maxArea(int[] arr) {
         int n = arr.length;
        int maxArea = 0;

        // Check every pair
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int width = j - i;

                int height = Math.min(arr[i], arr[j]);

                int area = width * height;

                maxArea = Math.max(maxArea, area);
            }
        }

        return maxArea;
    }
}
