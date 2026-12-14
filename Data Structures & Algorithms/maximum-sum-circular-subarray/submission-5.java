class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int sumMin=0;
        int sumMax=0;

        int maxSum = Integer.MIN_VALUE;

        int minSum = Integer.MAX_VALUE;

        int totalSum = 0;

        for(int i=0;i<nums.length;i++){
            
            totalSum+=nums[i];
            sumMin+=nums[i];
            sumMax+=nums[i];

            maxSum = Math.max(maxSum,sumMax);

            if(sumMax<0){
                sumMax=0;
            }

            minSum = Math.min(minSum,sumMin);
            if(sumMin>0){
                sumMin=0;
            }
        }

        if(maxSum<0){
            return maxSum;
        }

        return Math.max(maxSum,totalSum-minSum);
    }
}