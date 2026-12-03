class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i]=i+1;
        }

        backtrack(nums,0,new ArrayList<>(),k);
        return ans;
    }

    public void backtrack(int[] nums,int st,List<Integer> tmp,int k){
        if(tmp.size()==k){
            ans.add(new ArrayList<>(tmp));
            return;
        }

        for(int i=st;i<nums.length;i++){
            tmp.add(nums[i]);
            backtrack(nums,i+1,tmp,k);
            tmp.remove(tmp.size()-1);
        }
    }
}