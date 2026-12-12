long long maxProduct(int* nums, int numsSize) {
    long long mx = 0;
    long long mx2 = 0;
    for (int i = 0; i < numsSize; i++) {
        long long v = nums[i] < 0 ? -(long long)nums[i] : (long long)nums[i];
        if (v > mx) {
            mx2 = mx;
            mx = v;
        } else if (v > mx2) {
            mx2 = v;
        }
    }
    return mx * mx2 * 100000;
}