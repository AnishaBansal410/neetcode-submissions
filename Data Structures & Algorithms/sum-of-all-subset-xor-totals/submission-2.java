class Solution {
    int sum=0;

    public int subsetXORSum(int[] nums) {
        backtrack(nums,0,new ArrayList<>());
        return sum;
    }

    public void backtrack(int[] nums,int st,List<Integer> tmp){
        int xor=0;
        for(int i:tmp){
            xor^=i;
        }
        sum+=xor;

        for(int i=st;i<nums.length;i++){
            tmp.add(nums[i]);
            backtrack(nums,i+1,tmp);
            tmp.remove(tmp.size()-1);
        }
    }
}