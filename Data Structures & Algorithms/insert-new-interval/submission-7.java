class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> ans=new ArrayList<>();
        int n=intervals.length;
        int i=0;
        while(i<n && intervals[i][1]< newInterval[0]){
            ans.add(intervals[i]);
            i++;
        }

        while(i<n && newInterval[1] >= intervals[i][0]){
            newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
            i++;
        }
        ans.add(newInterval);

        while(i< n){
            ans.add(intervals[i]);
            i++;
        }
        int ansSize=ans.size();
        int[][] arr=new int[ansSize][2];
        for(int j=0;j<ansSize;j++){
            arr[j][0]=ans.get(j)[0];
            arr[j][1]=ans.get(j)[1];
        }
        return arr;
    }
}
