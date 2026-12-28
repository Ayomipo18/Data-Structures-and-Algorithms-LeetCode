class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> complementsStore = new HashMap<>();
        for(int index=0; index < nums.length; index++) {
            int num = nums[index];
            int complement = target - num;
            if(complementsStore.containsKey(complement)) {
                return new int[]{index, complementsStore.get(complement)};
            }
            complementsStore.put(num, index);
        }
        return new int[0];
    }
}