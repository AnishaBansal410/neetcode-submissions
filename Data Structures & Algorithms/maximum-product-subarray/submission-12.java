class Solution {
    public int maxProduct(int[] nums) {
        int max = 1;
        int min = 1;

        int finalMax = Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            int tmp = max;

            max = Math.max(nums[i],Math.max(nums[i]*max,nums[i]*min));
            min = Math.min(nums[i],Math.min(nums[i]*tmp,nums[i]*min));

            finalMax = Math.max(finalMax,max);
        }

        return finalMax;
    }
}
