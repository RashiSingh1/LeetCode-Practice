class Solution {
    public int[] arrayChange(int[] nums, int[][] opers) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i = 0; i < opers.length; i++){
            int oldVal = opers[i][0], newVal = opers[i][1], index = map.get(oldVal);
            nums[index] = newVal;
            map.remove(oldVal);
            map.put(newVal, index);
        }
        return nums;
    }
}

