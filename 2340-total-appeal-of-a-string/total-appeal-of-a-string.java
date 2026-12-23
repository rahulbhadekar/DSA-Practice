import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long totalAppeal = 0;
        
        // Stores the last seen index of each lowercase character ('a' to 'z')
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        for (int i = 0; i < n; i++) {
            int charIndex = s.charAt(i) - 'a';
            
            // Choices for start index * Choices for end index
            long leftChoices = i - lastSeen[charIndex];
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            
            // Update the last seen position of the current character
            lastSeen[charIndex] = i;
        }
        
        return totalAppeal;
    }
}
