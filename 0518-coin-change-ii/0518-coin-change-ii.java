class Solution {
    Map<String, Integer> mp = new HashMap<>();

    public  int solve(int[] nums, int tar, int sum, int i) {
        if (sum == tar) {
            return 1;
        }
        if (i >= nums.length || sum > tar) {
            return 0;
        }
        String key = i+","+sum;
        if(mp.containsKey(key)){
            return mp.get(key);
        }
        int inc = solve(nums, tar, sum + nums[i], i);
        int exc = solve(nums, tar, sum, i + 1);
        mp.put(key,inc+exc);
        return mp.get(key);
    }

    public int change(int amount, int[] coins) {
        int ans = solve(coins, amount, 0, 0);
        return ans;
    }
}