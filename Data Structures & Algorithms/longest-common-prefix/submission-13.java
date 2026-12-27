class Solution {
    public String longestCommonPrefix(String[] strs) {

        String firstStr= strs[0];

        for( int i=0; i< firstStr.length(); i++){

            for( int j=1; j<strs.length; j++){

                if(i >= strs[j].length() || strs[j].charAt(i) != firstStr.charAt(i) ){
                    return firstStr.substring(0, i); 
                }
            }
        }
        return strs[0];

        // T.C : O(N*M)
    }
}