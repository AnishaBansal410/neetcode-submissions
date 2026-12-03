class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums,0,new ArrayList<>());
        return ans;
    }

    public void backtrack(int[] nums,int st,List<Integer> tmp){
        ans.add(new ArrayList<>(tmp));

        for(int i=st;i<nums.length;i++){
            tmp.add(nums[i]);
            backtrack(nums,i+1,tmp);
            tmp.remove(tmp.size()-1);
        }
    }
}
