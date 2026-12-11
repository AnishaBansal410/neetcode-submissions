class Solution {
    public int longestConsecutive(int[] nums) {
        int ans = 0;

        HashSet<Integer> set = new HashSet<>();
        for(int i:nums){
            set.add(i);
        }

        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i]-1)){
                continue;
            }
            int st=nums[i];
            int curr=0;
            while(set.contains(st)){
                curr++;
                st++;
            }
            ans=Math.max(ans,curr);
        }

        return ans;
    }
}
