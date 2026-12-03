class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=weights[0];
        int high=0;
        for(int w:weights){
            if(w>low){
                low=w;
            }
            high+=w;
        }
        int ans=high;
        while(low<=high){
            int mid= low + (high-low) / 2;
            if (canShip(weights, days, mid)) {
                ans = mid;      
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }

    private boolean canShip(int weights[], int days, int capacity){
        int daysUsed=1;
        int currentLoad=0;

        for(int w : weights){
            if(currentLoad+w>capacity){
                daysUsed++;
                currentLoad = w;
            }else{
                currentLoad += w;
            }
        }
        return daysUsed <= days;
    }
}