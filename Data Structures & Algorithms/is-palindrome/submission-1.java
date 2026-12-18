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

         String original = sb.toString();

        StringBuilder reversed = new StringBuilder();

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed.append(original.charAt(i));
        }

        return original.equals(reversed.toString());


        

    
    }
}
