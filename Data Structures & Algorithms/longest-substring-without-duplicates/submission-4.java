class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int right=0;
        int maxLength=0;

        Set<Character> hashSet= new HashSet<>();

        for( right=0; right<s.length(); right++){
            
            while(hashSet.contains(s.charAt(right))){
                hashSet.remove(s.charAt(left));
                left++;
            }
            hashSet.add(s.charAt(right));

            maxLength= Math.max(maxLength, right-left+1);

        }
      return maxLength;  
    }
}
