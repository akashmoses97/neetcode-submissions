class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valToIndexMap = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            valToIndexMap.put(nums[i], i);
        }

        for(int i=0; i<nums.length; i++){
            int complement = target-nums[i];

            if(valToIndexMap.containsKey(complement)) {
                int idx = valToIndexMap.get(complement);
                if(i != idx){
                    return new int[]{Math.min(i, idx),Math.max(i, idx)};
                }             
            }
        }

        return new int[]{-1, -1};
    }
}
