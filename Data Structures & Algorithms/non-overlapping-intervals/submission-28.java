class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);

        int remove=0;

        int end=-500001;

        for(int[] interval:intervals){
            if(interval[0]<end){
                remove++;
            }
            else{
                end=interval[1];
            }
        }

        return remove;
    }
}
