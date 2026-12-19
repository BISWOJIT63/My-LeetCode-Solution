class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        boolean []check = new boolean[n];
        backtrack(nums,n,check,list);
        return ans;
    }
    public void backtrack(int []nums, int n,boolean []check, List<Integer> list){
        if(list.size() == n){
            if(!ans.contains(list)){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        for(int i = 0; i < n; i++){
            if(!check[i]){
                check[i] = true;
                list.add(nums[i]);
                backtrack(nums,n,check,list);
                check[i] = false;
                list.removeLast();
            }
        }
    }
}