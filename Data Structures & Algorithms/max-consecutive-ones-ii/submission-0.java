class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int i=0;
        int j=0;

        int count =0;
        int max =0;
        while(j<n){
            if(nums[j] == 0){
            count++;
            }
            while(count >1){
                if(nums[i] ==0){
                    count--;
                }
                i++;
            }
            max = Math.max(max,j-i+1);
            j++;

        }

        return max;
    }
}
