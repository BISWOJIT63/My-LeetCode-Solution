class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        if(n == 0) return ans;
        List<Integer> arr = new ArrayList<>();
        boolean[] check = new boolean[n];
        backtrack(0,check,arr,n,nums);
        return ans;
    }
    public void backtrack(int idx ,boolean []check, List<Integer> arr,int n,int[] nums){
        if(arr.size() == n){
                ans.add(new ArrayList<>(arr));
            return;
        }
        for(int i = 0; i < n; i++){
            if(!check[i]){
                arr.add(nums[i]);
                check[i] = true;
                backtrack(idx+1,check,arr,n,nums);
                arr.removeLast();
                check[i] = false;
            }
        }
    }

}