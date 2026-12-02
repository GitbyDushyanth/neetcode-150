class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int best = 0;
        int l = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        int maxFreq = 0;
        for(int r=0;r<n;r++){
            char ch = s.charAt(r);
            int cnt = map.getOrDefault(ch, 0) + 1;
            map.put(ch, cnt);
            if(cnt > maxFreq){
                maxFreq = cnt;
            }
            while ((r - l + 1) - maxFreq > k) {
                char leftChar = s.charAt(l);
                int leftCnt = map.get(leftChar) - 1;
                if (leftCnt == 0) {
                    map.remove(leftChar);
                } else {
                    map.put(leftChar, leftCnt);
                }
                l++;
            }
            best = Math.max(best, r-l+1);
        }
        return best;
    }
}
