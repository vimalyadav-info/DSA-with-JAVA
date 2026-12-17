
class _42_TrappingRainWater {
    public int trap(int[] height) {
        int n = height.length;
    int pMax[]= new int [n];
    pMax[0]= height[0];
    for(int i=1; i<n; i++){
        pMax[i]= Math.max(height[i], pMax[i-1]);
    }
    int sMax[]= new int[n];
    sMax[n-1]= height[n-1];
    for(int i=n-2; i>=0; i--){
        sMax[i]= Math.max(height[i], sMax[i+1]);
    }
    int trappedWater= 0;
    for(int i=0; i<n; i++){
        int waterLevel= Math.min(pMax[i], sMax[i]);
        trappedWater+= waterLevel -height[i];
    }
    
    return trappedWater;
    }
}