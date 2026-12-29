class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;

        int max = 0;
        int min = 0;

        int sum=0;

        for(int i=0;i<nums.length;i++){

            sum+=nums[i];
            
            max+=nums[i];
            maxSum=Math.max(maxSum,max);

            if(max<0){
                max=0;
            }

            min+=nums[i];
            minSum=Math.min(min,minSum);

            if(min>0){
                min=0;
            }
        }

        if(maxSum<0){
            return maxSum;
        }

        return Math.max(maxSum,sum-minSum);
    }
}