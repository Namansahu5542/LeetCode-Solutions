class Solution {
    public static int solve(int n,int[] qb){
        if(n==0||n==1){
            return 1;
        }
        if(qb[n]!=0){
            return qb[n];
        }
        int ans = solve(n-1,qb)+solve(n-2,qb);
        qb[n]=ans;
        return ans;
    }
    public int climbStairs(int n) {
        int ans = solve(n,new int[n+1]);
        return ans;
    }
}