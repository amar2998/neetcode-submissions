class Solution {
    public int[][] merge(int[][] intervals) {
        //step 1
        // get the largest start

        int largestStart=0;
        for(int i=0;i<intervals.length;i++){
            largestStart=Math.max(largestStart,intervals[i][0]);
        }

        //second step create the numeric map an array[]
        int[] mp=new int[largestStart+1];
        //store the largest end in the starting index
        for(int i=0;i<intervals.length;i++){
            int start=intervals[i][0];
            int end=intervals[i][1];
            mp[start]=Math.max(mp[start],end+1);
        }

        int finalIntervalSize=0;
        int intervalStart=-1;
        int have=-1;
        for(int i=0;i<mp.length;i++){
            if(mp[i]!=0){
                if(intervalStart==-1){
                    intervalStart=i;
                }
                have=Math.max(have,mp[i]-1);
            }
            if(have==i){
                intervals[finalIntervalSize++]=new int[] {intervalStart,have};
                intervalStart=-1;
                have=-1;
            }
        }
        if(intervalStart!=-1){
            intervals[finalIntervalSize++]=new int[]{intervalStart,have};
        }
        if(finalIntervalSize==intervals.length){
            return intervals;
        }
        int [][] ans=new int[finalIntervalSize][];
        for(int i=0;i<finalIntervalSize;i++){
            ans[i]=intervals[i];
        }
        return ans;
    }
}
