
class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int k = s1.length();

        if (k > s2.length()) {
            return false;
        }

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        // Count characters of s1
        for (int i = 0; i < k; i++) {
            count1[s1.charAt(i) - 'a']++;
            count2[s2.charAt(i) - 'a']++;
        }

        // Compare first window
        if (Arrays.equals(count1, count2)) {
            return true;
        }

        // Sliding Window
        for (int right = k; right < s2.length(); right++) {

            count2[s2.charAt(right) - 'a']++;

            count2[s2.charAt(right - k) - 'a']--;

            if (Arrays.equals(count1, count2)) {
                return true;
            }
        }

        return false;
    }
}

        
    
