class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Using Max Heap(Priorty Queue)

        // Frequency count using map
        Map<Integer, Integer> map= new HashMap<>();
        for( int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        // Initialize the priorty queue

        PriorityQueue<Integer> maxHeap= new PriorityQueue<>((a,b) -> map.get(b)- map.get(a));

        // Setting value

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
        // Insert in min Heap priorty queue: O(MlogK)
        // Fetch First K elements from the min Heap : O(klogK)

        // O(N) + O(MlogK)+ O(klogk) = O(N + MlogK) 
    }
}
