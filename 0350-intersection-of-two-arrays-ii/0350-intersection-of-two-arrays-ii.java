class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        ArrayList<Integer> list = new ArrayList();
        for (int i = 0; i < nums1.length; i++) {
            hm.put(nums1[i], hm.getOrDefault(nums1[i], 0) + 1);
        }
        for (int i = 0; i < nums2.length; i++) {
            if (hm.getOrDefault(nums2[i], 0) != 0) {
                if (!list.contains(nums2[i])) {
                    list.add(nums2[i]);
                } else if (hm.get(nums2[i]) >= 2) {
                    list.add(nums2[i]);
                    hm.put(nums2[i], hm.getOrDefault(nums2[i], 0) - 1);

                }

            }
        }
        int[] result = new int[list.size()];
        int i = 0;

        for (int val : list) {
            result[i++] = val;
        }
        return result;
    }
}