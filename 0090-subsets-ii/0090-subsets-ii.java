class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        int n = nums.length;
        List<Integer> list = new ArrayList<>();
        if(n == 0) return ans;
        Arrays.sort(nums);
        backtrack(nums,list,n,0);
        return ans;
    }
    public void backtrack(int[]nums,List<Integer> list,int n,int idx){
        if(!ans.contains(list)){
            ans.add(new ArrayList<>(list));
        }
        for(int i = idx; i < n; i++){
            if(i > idx && nums[i] == nums[i-1]) continue;
            list.add(nums[i]);
            backtrack(nums,list,n,i+1);
            list.remove(list.size()-1);
        }
    }
}