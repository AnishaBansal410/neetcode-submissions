class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);

        List<int[]> arr = new ArrayList<>();

        int i=0;

        while(i<intervals.length){
            int j=i+1;
            int start = intervals[i][0];
            int end = intervals[i][1];

            while(j<intervals.length && intervals[j][0]<=end){
                end=Math.max(intervals[j][1],end);
                j++;
            }

            arr.add(new int[]{start,end});
            i=j;
        }

        int[][] ans = new int[arr.size()][2];
        int j=0;

        while(j<arr.size()){
            ans[j]=arr.get(j);
            j++;
        }

        return ans;
    }
}
