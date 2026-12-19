class Solution {
    int ans=0;
    public  void solve(int[] nums , int tar , int sum ,int i){
        if(i>=nums.length ){
            if(tar==sum){

            ans++;
            }
            return;
        }
       
      
        solve(nums,tar,sum+nums[i],i+1);
        
        solve(nums,tar,sum-nums[i],i+1);
    }
    public int findTargetSumWays(int[] nums, int target) {
        solve(nums,target,0,0);
        return ans;
    }
}