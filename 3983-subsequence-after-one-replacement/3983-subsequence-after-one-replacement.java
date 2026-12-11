import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] pref = new int[n];
        Arrays.fill(pref, m);
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                break;
            }
        }

        if (pref[n - 1] < m) {
            return true;
        }

        int[] suff = new int[n];
        Arrays.fill(suff, -1);
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                break;
            }
        }

        
        for (int i = 0; i < n; i++) {
            int leftEnd = (i == 0) ? -1 : pref[i - 1];
            int rightStart = (i == n - 1) ? m : suff[i + 1];

            if (leftEnd + 1 < rightStart) {
                return true;
            }
        }

        return false;
    }
}