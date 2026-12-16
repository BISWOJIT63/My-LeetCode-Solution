class Solution {
    public int maxProduct(int[] nums) {
        int fe = Integer.MIN_VALUE;
        int se = Integer.MIN_VALUE;
        int j = 0;
        for(int i = 0; i < nums.length; i++){
            if(fe <= nums[i]){
                fe = nums[i];
                j = i;
            }
        }
        for(int i = 0; i < nums.length; i++){
            if( j != i && se < nums[i] ){
                se = nums[i];
            }
        }
        return (se-1)*(fe-1);
    }
}