class Solution {
            List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        backtrack(n,n,"");
        return ans;
    }
    public void backtrack(int open,int close,String s){
         if (open == 0 && close == 0) {
            ans.add(s);
            return;
        }

        if (open > 0)
            backtrack(open - 1, close, s + "(");

        if (close > open)
            backtrack(open, close - 1, s + ")");
    }
}