class Solution {
public:
    int minLights(vector<int>& lights) {
        int n = lights.size();

        vector<pair<int,int>> intervals;

        // 1. Generate intervals covered by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) continue;

            int l = max(0, i - lights[i]);
            int r = min(n - 1, i + lights[i]);

            intervals.push_back({l, r});
        }

        // 2. Sort intervals
        sort(intervals.begin(), intervals.end());

        int ans = 0;
        int covered = -1;

        // 3. Find uncovered gaps
        for (auto &[l, r] : intervals) {

            if (l > covered + 1) {
                int gap = l - covered - 1;

                // Each additional bulb covers at most 3 positions
                ans += (gap + 2) / 3;
            }

            covered = max(covered, r);
        }

        // 4. Handle uncovered suffix
        if (covered < n - 1) {
            int gap = n - 1 - covered;
            ans += (gap + 2) / 3;
        }

        return ans;
    }
};