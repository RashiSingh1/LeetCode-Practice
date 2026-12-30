class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        int sum = 0, count = 0;
        for (int i = 1; i <= n; i++) {
            boolean isBanned = false;
            for (int j = 0; j < banned.length; j++) {
                if (i == banned[j]) {
                    isBanned = true;
                    break;
                }
            }
            if (isBanned) {
                continue;
            }
            if (sum + i <= maxSum) {
                sum = sum + i;
                count++;
            } else {
                break;
            }
        }
        return count;
    }
}
