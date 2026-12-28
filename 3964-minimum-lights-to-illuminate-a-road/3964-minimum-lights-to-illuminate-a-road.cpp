class Solution {
public:
    int minLights(vector<int>& lights) {
        int n = lights.size();
        vector<int> diff(n + 1), lit(n + 1);
        for (int i = 0; i < n; ++i)
            if (int v = lights[i]) {
                diff[max(0, i - v)]++;
                diff[min(n, i + v + 1)]--;
            }

        partial_sum(diff.begin(), diff.end(), lit.begin());
        int ans = 0;
        for (int i = 0; i < n;)
            if (lit[i]) {
                ++i;
            } else {  // dark: a new bulb at i + 1 lights i, i + 1, i + 2
                ++ans;
                i += 3;
            }
        return ans;
    }
};