class Solution {
    public int findMirrorException(int[] nums) {
         Set<Integer> s = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            s.add(nums[i]);
        }
         for(int i = 0; i < nums.length; i++){
            int n = nums[i];
            int rev = 0;
            while(n > 0){
                int rem = n%10;
                rev = rev*10+rem;
                n = n/10;
            }
            if(!s.contains(rev)) return nums[i];
        }
        return -1;
    }
}