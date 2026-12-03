class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    boolean[] used;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        used = new boolean[nums.length];
        backtrack(nums,0,new ArrayList<>());
        return ans;
    }

    public void backtrack(int[] nums,int st,List<Integer> tmp){
        ans.add(new ArrayList<>(tmp));

        for(int i=st;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1] && !used[i-1]){
                continue;
            }
            used[i]=true;
            tmp.add(nums[i]);
            backtrack(nums,i+1,tmp);
            tmp.remove(tmp.size()-1);
            used[i]=false;
        }
    }
}
