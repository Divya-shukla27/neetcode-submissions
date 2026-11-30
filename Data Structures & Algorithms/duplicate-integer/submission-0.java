class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> numMap = new HashMap<>();
        int n=nums.length;
         for (int i = 0; i < n; i++) {
            if(numMap.containsKey(nums[i])){
                int j=numMap.get(nums[i]);
                numMap.put(nums[i],j+1);
                return true;
            }
            else{
            numMap.put(nums[i], 1);}
        }
        return false;
    }
}