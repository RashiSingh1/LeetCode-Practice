class Solution {
    public int secondHighest(String s) {
        int max = -1, secMax = -1;
        for(int i=0;i<s.length();i++){
             char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int digit = ch - '0';
                if (digit > max) {
                    secMax = max;
                    max = digit;
                }
                else if (digit < max && digit > secMax) {
                    secMax = digit;
                }
            }
        }

        return secMax;
        }
    }

