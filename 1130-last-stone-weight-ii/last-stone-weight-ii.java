class Solution {
    public int[][] dp;
    public int lastStoneWeightII(int[] stones) {
        int total = 0;
        for(int num : stones){
            total += num;
        }
        int target = (total+1)/2;
        int n = stones.length;
        dp = new int[n][total];
        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i], -1);
        }
        return rec(0, 0, stones, total, target);
    }
    public int rec(int i, int sum, int[] stone, int total, int target){
        if(sum >= target || i >= stone.length){
            System.out.println(sum);
            return Math.abs(total - sum - sum);
        }
        if(dp[i][sum] != -1) return dp[i][sum];
        return dp[i][sum] = Math.min(rec(i+1, sum + stone[i], stone, total, target), 
                            rec(i+1, sum, stone, total, target));
    }
}