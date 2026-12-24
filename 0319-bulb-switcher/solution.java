class Solution {
    public int bulbSwitch(int n) {

        // approach 1 

         double res = Math.sqrt(n);
        return  (int) res;

        // appoach 2 
        // int low = 0, high =n, ans  = 0; 
        // while(low<= high){
        //     int mid = low + (high - low) / 2;
        //     if ((long) mid * mid <= n) {
        //         ans = mid;
        //         low = mid + 1;
        //     } else {
        //         high = mid - 1;
        //     }
        // }
        // return ans;
    }
}
