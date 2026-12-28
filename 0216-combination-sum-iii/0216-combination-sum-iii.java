class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> list = new ArrayList<>();
        backtrack(list,k,n,1,0);
        return ans;
    }
    public void backtrack(List<Integer> list, int k, int n, int idx, int sum){
        if(sum > n || list.size() > k) return;
        if(sum == n && list.size() == k){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i = idx; i < 10; i++){
            list.add(i);
            sum += i;
            backtrack(list,k,n,i+1,sum);
            list.remove(list.size()-1);
            sum -= i;
        }
    }
}