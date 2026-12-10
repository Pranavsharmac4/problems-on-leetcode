class Solution {

    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < n; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int x = op[0],
                y = op[1];
            int index = pos.get(x);
            nums[index] = y;
            pos.remove(x);
            pos.put(y, index);
        }

        return nums;
    }
}