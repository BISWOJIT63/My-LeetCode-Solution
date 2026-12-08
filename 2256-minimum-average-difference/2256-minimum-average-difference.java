class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];

        long val = nums[0];
        prefix[0] = nums[0];
        suffix[n-1] = 0;
        for(int i = 1; i < n; i++){
            val += nums[i];
            prefix[i] = val/(i+1);
            
            
        }
        val = nums[n-1];
        for(int i = n-2; i >= 0; i--){
            suffix[i] = val/(n-1-i);
            val += nums[i];
        }
        long ans = Long.MAX_VALUE;
        int idx = -1;
        for(int i = 0; i < n; i++){
            long diff =  Math.abs(prefix[i]-suffix[i]);
            if(ans > diff){
                idx = i;
                ans = Math.abs(prefix[i]-suffix[i]);
            }
        }
       
        return idx;
    }
}