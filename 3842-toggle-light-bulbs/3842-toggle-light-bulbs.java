class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int arr[] = new int[101];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < bulbs.size(); i++) {
            int key = bulbs.get(i);
            arr[key] = arr[key]+1;
        }
        for (int i = 1; i < 101; i++) {
            if (arr[i] % 2 != 0) {
                ans.add(i);
            }
        }
        return ans;
    }
}