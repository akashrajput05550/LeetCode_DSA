class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            map[i][i] = true;
        }
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }
        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                if (!map[sub.charAt(j)][s.charAt(i + j)]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }

        return false;
    }
}