class Solution {
    public int jump(int[] nums) {
        Integer dp[] = new Integer[nums.length + 1];
        int l = nums.length - 1;
dp[nums.length - 1] = 0;
        for (int i = nums.length - 1; i >= 0; i--) {
            int min = Integer.MAX_VALUE;
            if (nums[i] > 0) {

                for (int j = 1; j <= nums[i] && i + j < dp.length; j++) {
                    if(dp[i+j]!=null){

                    min = Math.min(min, dp[i + j]);
                    }
                }
            }
            if (min != Integer.MAX_VALUE) {

                dp[i] = min + 1;
            }
        }
        return dp[0];
    }
}