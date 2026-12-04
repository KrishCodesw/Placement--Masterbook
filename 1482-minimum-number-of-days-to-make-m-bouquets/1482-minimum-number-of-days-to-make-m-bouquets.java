class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        // Base case 
        if((long) m*k>bloomDay.length) return -1;

        int low = bloomDay[0];
        int high=0;
        for(int f:bloomDay){
            if(f<low){
                low=f;
            }else if(f>high){
                high=f;
            }
        }
        int ans=-1;

        while(low<=high){
            int mid=low+(high-low)/2;

            if(canMake(bloomDay,m,k,mid)){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    private boolean canMake(int []bloomDay, int m, int k , int day){
        int bouquets = 0;
        int adjacent = 0;
        for(int f:bloomDay){
            if(f<=day){
                adjacent++;
                if(adjacent==k){
                    bouquets++;
                    adjacent=0;;
                }
            }else{
                adjacent=0;
            }

        }
        return bouquets>=m;
    }
}