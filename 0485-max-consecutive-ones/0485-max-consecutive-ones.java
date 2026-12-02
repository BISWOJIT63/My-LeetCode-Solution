class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int cones=0;
        for(int i =0; i < nums.length; i++){
            if(nums[i] == 0){
                cones = 0;
                continue;
            }
            cones++;
            max = Math.max(max,cones);
        }
        return max;
    }
}