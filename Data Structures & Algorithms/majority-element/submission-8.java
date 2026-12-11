class Solution {
    public int majorityElement(int[] nums) {
        int candidate=nums[0];
        int ct=1;

        for(int i=1;i<nums.length;i++){
            if(nums[i]==candidate){
                ct++;
            }
            else{
                ct--;
                if(ct==0){
                    candidate=nums[i];
                    ct++;
                }
            }
        }

        return candidate;
    }
}