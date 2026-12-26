class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Using Max Heap(Priorty Queue)
        // Min Heap is better solution in this senario, we can check time Complexity

        // Frequency count using map
        Map<Integer, Integer> map= new HashMap<>();
        for( int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        // Initialize the priorty queue
        PriorityQueue<Integer> maxHeap= new PriorityQueue<>((a,b) -> map.get(b)- map.get(a));
        // Setting value to the max heap
        for(int num: map.keySet()){
            maxHeap.offer(num);
        }
        int result[]= new int[k];
        for( int i=0; i<k; i++){
            result[i]= maxHeap.poll();
        }
        return result;

        // Time Complexity: 
        // Frequncey Elements: O(N)
        // Insert in max Heap priorty queue: O(MlogM)
        // Fetch First K elements from the max Heap : O(klogM)

        // O(N) + O(MlogM)+ O(klogM) = O(N + MlogM) 
    }
}
