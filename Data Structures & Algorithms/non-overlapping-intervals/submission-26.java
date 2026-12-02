class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);
        int end = -500001;

        int ct=0;

        for(int[] t:intervals){
            if(t[0]<end){
                ct++;
            }
            else{
                end=t[1];
            }
        }

        return ct;
    }
}
