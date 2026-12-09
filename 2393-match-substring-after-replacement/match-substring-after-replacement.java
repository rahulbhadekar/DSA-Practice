class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];

        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m) {
                char oldChar = sub.charAt(j);
                char newChar = s.charAt(i + j);

                if (oldChar != newChar && !map[oldChar][newChar]) {
                    break;
                }

                j++;
            }

            if (j == m) {
                return true;
            }
        }

        return false;
    }
}