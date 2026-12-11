class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0;
        int k=0;

        while(i<nums.length){
            int j=i+1;
            while(j<nums.length && nums[j]==nums[j-1]){
                j++;
            }
            nums[k++]=nums[i];
            i=j;
        }

        return k;
    }
}