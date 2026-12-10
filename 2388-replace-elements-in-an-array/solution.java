class Solution {
    public int[] arrayChange(int[] nums, int[][] opers) {
        for(int i=0;i<opers.length;i++){
            int oldVal = opers[i][0];
            int newVal = opers[i][1];
            for(int j=0;j<nums.length;j++){
                if(nums[j]==oldVal){
                    nums[j] = newVal;
                    break;
                }
            }
        }
        return nums;
    }
}
