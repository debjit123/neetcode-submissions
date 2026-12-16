class Solution {
    public int longestConsecutive(int[] nums) {
        
        // Optimal Solution

        // We will insert in the hashset because for 
        //Why HashSet? To check whether a number exists in average O(1) time

        Set<Integer> hashSet= new HashSet<>();
        int maxLength=0;

        for(int num: nums){
            hashSet.add(num);
        }

        for ( int i=0; i<nums.length;i++){
            
            // We are considering the element as starting pint
            int count=1;
            if(!hashSet.contains(nums[i]-1)){
                int current=nums[i]+1;
                while( hashSet.contains(current)){
                    count++;
                    current++;
                }

            }

            maxLength=Math.max(maxLength, count);

        }

        return maxLength;
    }
}
