class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);

        int end = Integer.MIN_VALUE;
        int removals=0;

        for(int[] i : intervals){
            if(i[0]<end){
                removals++;
            }
            else{
                end=i[1];
            }
        }

        return removals;
    }
}
