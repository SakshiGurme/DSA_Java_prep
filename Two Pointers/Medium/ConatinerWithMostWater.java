/*
LEetcode: 11. Container With Most Water

You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]).

Find two lines that together with the x-axis form a container, such that the container contains the most water.

Return the maximum amount of water a container can store.
*/

class Solution {
    public int maxArea(int[] height) 
    {
        int maxarea=0;
        int area;
        int left=0;
        int right=height.length-1;
        while(left<right)
        {
            int width=Math.abs(left-right);
            int heights=Math.min(height[left],height[right]);
            area=width*heights;
            maxarea=Math.max(area,maxarea);
            
            //conditions to find next two lines
            if(height[left]<height[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return maxarea;
    }
}
