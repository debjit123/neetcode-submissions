class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> hashMap= new HashMap<>();

        for(int i=0; i<nums.length; i++){

            int remaining= target-nums[i];

            if(hashMap.containsKey(remaining)){
                return new int[]{ hashMap.get(remaining), i};
            }

            hashMap.put(nums[i], i);
        }

        return new int[]{};
        
    }
}
