// The API isBadVersion is defined for you.
// bool isBadVersion(int version);

class Solution {
public:
    int firstBadVersion(int n) {
        int l=1, r=n, m, ans;
        while(l<=r){
            m=l+((r-l)>>1);
            bool bad=isBadVersion(m);
            if (bad) {
                ans=m;
                r=m-1;
            } 
            else l=m+1;
        }
        return ans;
    }
};