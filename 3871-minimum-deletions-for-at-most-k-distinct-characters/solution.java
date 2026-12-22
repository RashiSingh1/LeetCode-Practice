class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int distinct = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }
        int ans = 0;
        while (distinct > k) {
            int min = Integer.MAX_VALUE, index = -1;
            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < min) {
                    min = freq[i];
                    index = i;
                }
            }
            ans += min;
            freq[index] = 0;
            distinct--;
        }
        return ans;
    }
}

