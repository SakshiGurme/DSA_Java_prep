class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> numSet = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int complement = target - nums[i];
            if(numSet.containsKey(complement))
                return new int[]{i,numSet.get(complement)};
            else{
                numSet.put(nums[i],i);
            }
        }
        return new int[]{0,0};
    }
}
