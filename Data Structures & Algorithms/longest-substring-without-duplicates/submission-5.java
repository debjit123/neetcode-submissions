
class Solution {
    public int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Step 1: Check if character already exists
            if (map.containsKey(ch)) {

                // Step 2: Move left pointer
                left = Math.max(left, map.get(ch) + 1);
            }

            // Step 3: Update latest index
            map.put(ch, right);

            // Step 4: Calculate window length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}