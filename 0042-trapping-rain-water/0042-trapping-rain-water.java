class Solution {
    public int trap(int[] height) {
        int l=0;
        int r=height.length-1;
        int leftmax=height[0];
        int rightmax=height[height.length-1];
        int water=0;
        while(l<=r){
            if(leftmax<=rightmax){
                if(leftmax>=height[l]){
                    water+=leftmax-height[l];
                }else{
                    leftmax=height[l];
                }
                l++;
            }else{
                if(rightmax>=height[r]){
                    water+=rightmax-height[r];
                }else{
                    rightmax=height[r];
                }
                r--;
            }
        }
        return water;
    }
}