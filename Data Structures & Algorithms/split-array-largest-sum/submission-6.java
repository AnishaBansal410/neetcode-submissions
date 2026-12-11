class Solution {
    public int splitArray(int[] nums, int k) {
        int min=0;
        int max=0;
        int ans=-1;
        
        for(int i:nums){
            min=Math.max(min,i);
            max+=i;
        }

        while(min<=max){
            int mid = min+(max-min)/2;

            if(isValid(nums,k,mid)){
                ans=mid;
                max=mid-1;
            }
            else{
                min=mid+1;
            }
        }

        return ans;
    }

    public boolean isValid(int[] nums,int k,int maxSum){

        int i=0;
        int subArrays=0;

        while(i<nums.length){
            int j=i;
            int sum=0;

            while(j<nums.length && sum+nums[j]<=maxSum){
                sum+=nums[j++];
            }

            i=j;
            subArrays++;

            if(subArrays>k){
                return false;
            }
        }

        return subArrays<=k;
    }
}