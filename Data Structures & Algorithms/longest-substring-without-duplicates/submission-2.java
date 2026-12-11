class Solution {
    public int lengthOfLongestSubstring(String s) {

        int maxLength=0;

        for( int i=0; i<s.length(); i++){

            Set<Character> hashSet= new HashSet<>();

            for( int j=i; j<s.length(); j++){

                char ch = s.charAt(j);


                if(hashSet.contains(ch)){
                    break;
                }
                
                hashSet.add(ch);

                maxLength= Math.max(maxLength, j-i+1);


            }
        }

        return maxLength;
        
    }
}
