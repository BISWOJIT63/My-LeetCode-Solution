class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hm = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            String sb = arr[i];
            hm.put(sb, hm.getOrDefault(sb, 0) + 1);
        }
        for (int i = 0; i < arr.length; i++) {
            if (hm.get(arr[i]) == 1) {
                k--;

                if (k == 0) {
                    return arr[i];
                }
            }
        }
        return "";
    }
}