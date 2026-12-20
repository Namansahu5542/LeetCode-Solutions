class Solution {
    Map<String, Integer> mp = new HashMap<>();

    public int solve(int nums[], int amt, int sum, int i) {

        if (sum == amt) {
            return 0;
        }

        if (i >= nums.length || sum > amt) {
            return Integer.MAX_VALUE;
        }

        String key = i + "," + sum;

        if (mp.containsKey(key)) {
            return mp.get(key);
        }

     
        int inc = solve(nums, amt, sum + nums[i], i);

        if (inc != Integer.MAX_VALUE) {
            inc = inc + 1;
        }

        
        int exc = solve(nums, amt, sum, i + 1);

        int ans = Math.min(inc, exc);

        mp.put(key, ans);

        return ans;
    }

    public int coinChange(int[] coins, int amount) {

        mp.clear();

        int ans = solve(coins, amount, 0, 0);

        if (ans == Integer.MAX_VALUE) {
            return -1;
        }

        return ans;
    }
}