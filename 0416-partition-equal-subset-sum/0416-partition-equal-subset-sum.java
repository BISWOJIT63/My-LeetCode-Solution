class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
        }
        if(sum%2 != 0) return false;
        return dp(nums,sum/2);
    }
    public boolean dp( int[] nums,int n){
        boolean [][] t = new boolean[nums.length+1][n+1];
        for(int i = 0; i < nums.length+1; i++){
            for(int j = 0; j < n+1; j++){
                if(i == 0){
                    t[i][j] = false;
                }
                else if(j == 0){
                    t[i][j] = true;
                }
                else if(nums[i-1] <= j){
                    t[i][j] = t[i-1][j] || t[i-1][j-nums[i-1]];

                }else{
                    t[i][j] = t[i-1][j];
                }
            }
        }
        
        return t[nums.length][n];

    }

}