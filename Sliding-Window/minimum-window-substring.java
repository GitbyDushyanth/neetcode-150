class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();
        StringBuilder res = new StringBuilder();

        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int ans = Integer.MAX_VALUE;
        int left = 0, start = -1;
        HashMap<Character, Integer> wind = new HashMap<>();
        for (int right = 0; right < m; right++) {
            char ch = s.charAt(right);
            wind.put(ch, wind.getOrDefault(ch, 0) + 1);
            boolean valid = true;
            for (char c : map.keySet()) {
                if (wind.getOrDefault(c, 0) < map.get(c)) {
                    valid = false;
                    break;
                }
            }
            while (valid) {
                if (ans > right - left + 1) {
                    ans = right - left + 1;
                    start = left;
                }
                wind.put(s.charAt(left), wind.get(s.charAt(left)) - 1);
                left++;
                for (char c : map.keySet()) {
                    if (wind.getOrDefault(c, 0) < map.get(c)) {
                        valid = false;
                        break;
                    }
                }
            }
        }
        return ans == Integer.MAX_VALUE ? "" : s.substring(start, start + ans);
    }
}
