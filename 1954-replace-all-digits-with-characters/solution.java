
class Solution {
    public String replaceDigits(String s) {
        char[] nums = s.toCharArray();
        for (int i = 1; i < nums.length; i += 2) {
            int x = nums[i] - '0';
            nums[i] = (char)(nums[i - 1] + x);
        }
        return new String(nums);
    }
}

