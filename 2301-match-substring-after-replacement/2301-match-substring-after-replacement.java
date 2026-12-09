class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canMap = new boolean[128][128];
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char fromSub = sub.charAt(j);
                char fromS = s.charAt(i + j);
                if (fromSub != fromS && !canMap[fromSub][fromS]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}