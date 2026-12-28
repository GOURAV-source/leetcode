class Solution {
    public int minLights(int[] lights) {
       int res = 0;
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v == 0) continue;
            int l = Math.max(0, i - v);
            int r = Math.min(n - 1, i + v);
            diff[l]++;
            diff[r + 1]--;
        }
        int count = 0, active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0) {
                count++;
                if (count == 3) {
                    count = 0;
                    res++;
                }
            } else if (count > 0) {
                count = 0;
                res++;
            }
        }
        if (count > 0) res++;
        return res;
    }
}