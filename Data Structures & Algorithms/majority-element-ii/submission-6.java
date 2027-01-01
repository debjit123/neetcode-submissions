class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int count1 = 0;
        int count2 = 0;
        int candidate1 = 0;
        int candidate2 = 0;

        // First pass: Find potential candidates
        for (int num : nums) {

            if (count1 == 0 && num != candidate2) {
                candidate1 = num;
                count1++;
            }
            else if (count2 == 0 && num != candidate1) {
                candidate2 = num;
                count2++;
            }
            else if (num == candidate1) {
                count1++;
            }
            else if (num == candidate2) {
                count2++;
            }
            else {
                count1--;
                count2--;
            }
        }

        // Second pass: Verify actual frequencies
        count1 = 0;
        count2 = 0;

        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            }
            if (num == candidate2) {
                count2++;
            }
        }

        // Add only candidates appearing more than n/3 times
        List<Integer> result = new ArrayList<>();

        if (count1 > nums.length / 3) {
            result.add(candidate1);
        }

        if (candidate1 != candidate2 && count2 > nums.length / 3) {
            result.add(candidate2);
        }

        return result;
    }
}