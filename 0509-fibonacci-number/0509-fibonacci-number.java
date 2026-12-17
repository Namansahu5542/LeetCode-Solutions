class Solution {
    public static int fibdp(int n, int[] qb) {
        if (n == 0 || n == 1) {
            return n;
        }
        if (qb[n] != 0) {
            return qb[n];
        }
        int sum = fibdp(n - 1, qb) + fibdp(n - 2, qb);
        qb[n] = sum;
        return sum;
    }

    public int fib(int n) {
        int ans = fibdp(n, new int[n + 1]);
        return ans;
    }
}