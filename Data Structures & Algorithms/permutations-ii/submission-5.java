class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    boolean[] used;

    public List<List<Integer>> permuteUnique(int[] nums) {
        used = new boolean[nums.length];
        Arrays.sort(nums);
        backtrack(nums,new ArrayList<>());
        return ans;
    }

    public void backtrack(int[] nums,List<Integer> tmp){
        if(tmp.size()==nums.length){
            ans.add(new ArrayList<>(tmp));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }

            if(i>0 && nums[i]==nums[i-1] && !used[i-1]){
                continue;
            }

            tmp.add(nums[i]);
            used[i]=true;
            backtrack(nums,tmp);
            used[i]=false;
            tmp.remove(tmp.size()-1);
        }
    }
}