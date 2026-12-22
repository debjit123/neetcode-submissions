class Solution {
    public int subarraySum(int[] nums, int k) {

        // [1,4,1,2,6] k=3 normal array to explain the intution
        // [1,-1] k=0 , this is edge case , so adding in the map.put(0,1)
        // [1,-1,0], [2,-2,2,-2] k=0 this will give an idea why we are maintaing the frequencey of the prefix sum
        
        // Using Perfix sum + hashMap

        int count=0;
        int prefixSum=0;
        Map<Integer, Integer> hashMap= new HashMap<>();
        hashMap.put(0,1);
        for(int i=0; i< nums.length; i++){

            prefixSum+= nums[i];

            int prevPrefixSum= prefixSum-k;

            if(hashMap.containsKey(prevPrefixSum)){
                count+= hashMap.get(prevPrefixSum);
            }

            hashMap.put(prefixSum, hashMap.getOrDefault(prefixSum, 0) +1);
        }

      return count;
    }
}