class Solution {
    public boolean isValid(String s) {

        //Brute force Solution

        if (s.length() % 2 != 0) {
            return false;
        }

        // Repeatedly replace adjacent valid pairs until none remain
        while (s.contains("()") || s.contains("{}") || s.contains("[]")) {
            s = s.replace("()", "")
                 .replace("{}", "")
                 .replace("[]", "");
        }

        // Valid only if all characters were removed
        return s.isEmpty();
        
    }
}
