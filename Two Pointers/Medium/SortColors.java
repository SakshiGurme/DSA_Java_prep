
/*
LeetCode:75
-Time complexity:O(n)
*/
/*
Here we use three pointers 
low and mid on 0 and high at end
if mid =1 then just increment mid
and if its =2 then swap mid and high and dec high only
if its =0 then swap low and mid inc both
because after swaping for zero we need to move forward
and 1 is its postion thts in middle
and for 2 swap wtih mid then only dec high coz mid having new elemnt needs to be checked again;
*/

class Solution {
    public void sortColors(int[] nums) 
    {
        int low=0;
        int mid=0;
        int high=nums.length-1;
        while(mid<=high)
        {
            if(nums[mid]==0)
            {
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                low++;
                mid++;
            }
            else if(nums[mid]==1)
            {
                mid++;
            }
            else
            {
                int temp=nums[high];
                nums[high]=nums[mid];
                nums[mid]=temp;
                high--;
            }
        }
         
    }
}
