class Solution {
    public boolean hasDuplicate(int[] nums) {

        Set<Integer> duplicateSet= new HashSet<>();

        for(int num: nums){
        
         if(duplicateSet.contains(num)){
            return true;
         }
         else{
           duplicateSet.add(num);
         }       
        }   

        return false;
    }
}