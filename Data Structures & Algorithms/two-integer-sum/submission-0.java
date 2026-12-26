class Solution {
    public int[] twoSum(int[] nums, int target) {
            
        HashMap<Integer, Integer> numss = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int val = target - nums[i];

            // 1. Check if complement already exists
            if (numss.containsKey(val)) {
                return new int[]{numss.get(val), i};
            }

            // 2. If not found, insert current element
            numss.put(nums[i], i);
        }

        return new int[]{};

    }
}
