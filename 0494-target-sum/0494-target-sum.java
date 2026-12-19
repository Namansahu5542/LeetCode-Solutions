import java.util.*;

class Solution {

    HashMap<String, Integer> dp = new HashMap<>();

    public int solve(int[] nums, int tar, int sum, int i) {

        if (i == nums.length) {
            return sum == tar ? 1 : 0;
        }

        String key = i + "," + sum;

        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        int add = solve(nums, tar, sum + nums[i], i + 1);

        int subtract = solve(nums, tar, sum - nums[i], i + 1);

        dp.put(key, add + subtract);

        return dp.get(key);
    }

    public int findTargetSumWays(int[] nums, int target) {
        dp.clear();
        return solve(nums, target, 0, 0);
    }
}