class Solution {
    public List<String> buildArray(int[] target, int n) {
        Stack<Integer> stack = new Stack<>();
        ArrayList<String> list = new ArrayList<>();
        int idx = 0;
        int len = target.length;
        for(int i = 1; i < n+1; i++){
            if(idx == target.length) return list;
                 list.add("Push");
            if( i != target[idx]){
                 list.add("Pop");
            }else{
                idx++;
            }
        }
        return list;
    }
}