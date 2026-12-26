class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for(int i = 0; i < stones.length;i++){
            maxHeap.offer(stones[i]);
        }
        while(maxHeap.size() > 1){
            
            int n1 = maxHeap.poll();
            
            int n2 = maxHeap.poll();
            int dif = Math.abs(n1-n2);
            if(dif > 0)maxHeap.offer(dif);
        }
        System.out.println(maxHeap);
        if(maxHeap.size() == 0) return 0;
        return maxHeap.poll();
    }
}