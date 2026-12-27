class Solution {
    public int trap(int[] height) {
         int leftMax[]=new int[height.length];
   leftMax[0]=height[0];
   for(int i=1;i<height.length;i++){
    leftMax[i]=Math.max(height[i],leftMax[i-1]);
   }

   //calculate right max boundary -array
   int rightMax[]=new int[height.length];
    rightMax[rightMax.length-1]=height[height.length-1];
   for(int j=rightMax.length
   -2;j>=0;j--){
   rightMax[j]=Math.max(height[j],rightMax[j+1]);

   }
     int trappedwater=0;
   //loop
   for(int i=0;i<height.length;i++){
     int waterLevel=Math.min(leftMax[i],rightMax[i]);
 
     //waterlevel=min(leftmax bound,rightmax bound)
     trappedwater += waterLevel-height[i];
   }

   return trappedwater;
    }
}