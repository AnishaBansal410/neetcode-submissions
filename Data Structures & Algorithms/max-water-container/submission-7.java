class Solution {
    public int maxArea(int[] heights) {
        int ans=Integer.MIN_VALUE;

        int st=0,end=heights.length-1;

        while(st<end){
            ans=Math.max((end-st)*Math.min(heights[end],heights[st]),ans);

            if(heights[st]>heights[end]){
                end--;
            }
            else{
                st++;
            }
        }

        return ans;
    }
}
