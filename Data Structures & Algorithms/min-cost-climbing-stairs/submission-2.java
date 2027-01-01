class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int twoStepBefore = 0;
        int oneStepBefore = 0;
        for(int i = 2; i <= cost.length; i++){
            int takeOneStep = oneStepBefore + cost[i-1];
            int takeTwoStep = twoStepBefore + cost[i-2];
            int current = Math.min(takeOneStep , takeTwoStep);

            twoStepBefore = oneStepBefore;
            oneStepBefore = current;
        }
        return oneStepBefore;
    }
}
