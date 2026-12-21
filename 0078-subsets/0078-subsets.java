class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        backtrack(0,nums,n,list);
        return ans;
    }
    public void backtrack(int st, int[] nums, int n, List<Integer> list){
        if(st > n){
            return;
        }
        if(!ans.contains(list)){
            ans.add(new ArrayList<>(list));
        }
        for(int i = st; i < n; i++){
            list.add(nums[i]);
            backtrack(i+1,nums,n,list);
            list.remove(list.size()-1);
        }
    }
}