/*
Leetcode : 26. Remove Duplicates from Sorted Array
You are given an integer array nums sorted in non-decreasing order. Let k be the number of distinct elements in nums.
Your task is to:
Modify nums in-place so that its first k elements contain each distinct value exactly once, in sorted order.
Return k.
Only the first k elements of nums are checked. The remaining elements can have any value, and you do not need to change the length of the array.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/
class Solution {
    public int removeDuplicates(int[] nums) 
    {
        int freq=1;
        int ans=0;
        int j=1;
        while(j<nums.length)
        {
            if(nums[j]==nums[j-1])
            {
                j++;
                continue;
                
            }
            else
            {
                nums[ans+1]=nums[j];
                ans++;
                j++;
                freq++;
            }
        }
        return freq;
    }
}
