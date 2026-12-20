class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> list = new ArrayList<>();
        backtrack(list,n,k,1);
        return ans;
    }
    public void backtrack(List<Integer> list,int n,int k,int s){
        if(list.size() == k){
                ans.add(new ArrayList<>(list));
            return;
        }
        for(int i = s; i <= n; i++){
            list.add(i);
            backtrack(list,n,k,i+1);
            list.removeLast();
        }
    }
}