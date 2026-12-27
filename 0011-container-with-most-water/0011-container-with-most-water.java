class Solution {
    public int maxArea(int[] height) {

        int l=0;
        int r=height.length-1;
        int max=0;
        while(l<r){

          int h=Math.min(height[l],height[r]);
         int  width=r-l;

        int sum =h*width;
        max=Math.max(max,sum);

     if(height[l]<height[r]){
        l++;
     }else{
        r--;

     }
 
    }
      return max;
}}