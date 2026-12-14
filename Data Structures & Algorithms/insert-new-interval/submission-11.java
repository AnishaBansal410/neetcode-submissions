class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        
        List<int[]> ans = new ArrayList<>();

        int i=0;

        while(i<intervals.length && intervals[i][1]<newInterval[0]){
            ans.add(intervals[i]);
            i++;
        }

        int start = newInterval[0];
        int end = newInterval[1];

        while(i<intervals.length && intervals[i][0]<=end){
            start = Math.min(start,intervals[i][0]);
            end = Math.max(end,intervals[i][1]);
            i++;
        }

        ans.add(new int[]{start,end});

        while(i<intervals.length){
            ans.add(intervals[i++]);
        }

        int[][] res = new int[ans.size()][2];

        for(int k=0;k<res.length;k++){
            res[k]=ans.get(k);
        }

        return res;
    }
}
