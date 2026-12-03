class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    boolean[] used;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        used = new boolean[candidates.length];

        backtrack(candidates,0,target,new ArrayList<>());

        return ans;
    }

    public void backtrack(int[] candidates,int st,int target,List<Integer> tmp){
        if(target==0){
            ans.add(new ArrayList<>(tmp));
            return;
        }

        for(int i=st;i<candidates.length;i++){
            if(candidates[i]>target){
                break;
            }
            if(i>0 && candidates[i]==candidates[i-1] && !used[i-1]){
                continue;
            }

            used[i]=true;
            tmp.add(candidates[i]);
            backtrack(candidates,i+1,target-candidates[i],tmp);
            tmp.remove(tmp.size()-1);
            used[i]=false;
        }
    }
}
