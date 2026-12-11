class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int right=0;
        int maxLength=0;

        Set<Character> hashSet= new HashSet<>();

        for( left=0; left<s.length(); left++){
            
            while(hashSet.contains(s.charAt(left))){
                hashSet.remove(s.charAt(right));
                right++;
            }
            hashSet.add(s.charAt(left));

            maxLength= Math.max(maxLength, left-right+1);

        }
      return maxLength;  
    }
}
