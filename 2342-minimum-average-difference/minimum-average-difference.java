class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long totalsum=0;
        long prefixsum=0;
        int minindex=0;
        long mindiff=Long.MAX_VALUE;
        for(int i:nums){
            totalsum+=i;
        }
        for(int i=0;i<n;i++){
            prefixsum+=nums[i];
            long leftAvg=prefixsum/(i+1);
            long rightAvg=(i==n-1)?0:(totalsum-prefixsum)/(n-i-1);
            long diff=Math.abs(rightAvg-leftAvg);

            if(diff<mindiff){
                mindiff=diff;
                minindex=i;
                if(mindiff==0){
                    return minindex;
                }
            }
        }
        return minindex;
    }
}