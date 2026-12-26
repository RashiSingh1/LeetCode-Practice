class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];
        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            isOn[num] = !isOn[num];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
