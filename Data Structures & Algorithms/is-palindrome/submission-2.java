class Solution {
    public boolean isPalindrome(String s) {

         // Brute force solution uisng reverse the string 

         StringBuilder sb= new StringBuilder();
        
         for( int i=0; i< s.length(); i++){
            char lowerCharacter= Character.toLowerCase(s.charAt(i));

            if(Character.isLetterOrDigit(lowerCharacter)){
                sb.append(lowerCharacter);
            }
         }

        StringBuilder reversed = new StringBuilder();

        for (int i = sb.length() - 1; i >= 0; i--) {
            reversed.append(sb.charAt(i));
        }

        return sb.toString().equals(reversed.toString());


        

    
    }
}
