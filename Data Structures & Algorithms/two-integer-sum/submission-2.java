class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valToIndex = new HashMap<>(nums.length * 2);

        for (int i = 0; i < nums.length; i++) {
            Integer idx = valToIndex.get(target - nums[i]);
            if (idx != null) {
                return new int[]{idx, i};
            }
            valToIndex.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }
}