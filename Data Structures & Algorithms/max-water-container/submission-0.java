class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;

        int i=0;
        int j=n-1;
        int maxi = Integer.MIN_VALUE;
        while(i <= j)
        {
            int hgt = Math.min(heights[i],heights[j]);
            int width = j-i;

            int area = hgt * width;
            maxi = Math.max(area,maxi);
            if(heights[i] <= heights[j])
            {
                i++;
            }
            else
            {
                j--;
            }
        }
        return maxi;
    }
}
