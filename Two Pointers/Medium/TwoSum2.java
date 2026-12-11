/*
Leetcode:167
Two Sum 2- Input array is sorted
-Time complexity-O(n)
*/
class Solution {
    public int[] twoSum(int[] numbers, int target) 
    {    int sum=0;
         int left=0;
         int right=numbers.length-1;
        while(left<right)
         {
            sum=numbers[left]+numbers[right];
            if(sum==target)
            {
                return new int[]{left+1,right+1};
            }
            else if(sum>target)
            {
                right--;
            }
            else
            {
                left++;
            }
         }
         return new int[]{-1,-1};

    }
}
