package Searching;

public class SelectingBadVersion {
    public int firstBadVersion(int n) {
        int start=1;
        int end=n;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(isBadVersion(mid)){
                ans=mid;
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return ans;
    }

    private boolean isBadVersion(int mid) {
        // Implementation would depend on the specific problem requirements
        return false;
    }
}
