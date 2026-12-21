package phase2;

public class KokoEatingBananas {
    public static int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end = 0;
        //just to find out the max pile
        for(int pile: piles){
            end = Math.max(end, pile);
        }

        int ans = end;
        while(start <= end){
            int mid = start + (end - start)/2;

            int hoursNeeded = 0;
            for(int pile: piles){
                hoursNeeded += (pile+mid-1)/mid;

                if(hoursNeeded > h){
                    break;
                }
            }
            if(hoursNeeded <=h){
                ans = mid;
                end = mid -1;
            } else {
                start = mid+1;
            }
        }
        return ans;
    }
}