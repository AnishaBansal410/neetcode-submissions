class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int i=0;
        List<int[]> arr = new ArrayList<>();

        while(i<intervals.length && intervals[i][1]<newInterval[0]){
            arr.add(intervals[i]);
            i++;
        }

        int start = newInterval[0];
        int end = newInterval[1];

        while(i<intervals.length && intervals[i][0]<=end){
            start=Math.min(intervals[i][0],start);
            end=Math.max(intervals[i][1],end);
            i++;
        }

        arr.add(new int[]{start,end});

        while(i<intervals.length){
            arr.add(intervals[i++]);
        }

        int[][] ans = new int[arr.size()][2];
        int j=0;

        while(j<ans.length){
            ans[j]=arr.get(j);
            j++;
        }

        return ans;
    }
}
