class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()){
            return false;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        // Store frequency of characters in s1
        for(int i = 0; i < s1.length(); i++){
            freq1[s1.charAt(i) - 'a']++;
            freq2[s2.charAt(i) - 'a']++;
        }

        // Check first window
        if(Arrays.equals(freq1, freq2)){
            return true;
        }

        // Sliding window
        int left = 0;

        for(int right = s1.length(); right < s2.length(); right++){

            // Add new character
            freq2[s2.charAt(right) - 'a']++;

            // Remove character going out of window
            freq2[s2.charAt(left) - 'a']--;

            left++;

            if(Arrays.equals(freq1, freq2)){
                return true;
            }
        }

        return false;
    }
}