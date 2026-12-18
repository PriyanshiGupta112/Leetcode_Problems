class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        String[] toravenilu = queries;
        int n = s.length();
        int[] pref = new int[n - 1], suff = new int[n - 1];

        int mask = 0;
        for (int i = 0; i < n - 1; i++) {
            mask |= 1 << (s.charAt(i) - 'a');
            pref[i] = mask;
        }
        mask = 0;
        for (int i = n - 2; i >= 0; i--) {
            mask |= 1 << (s.charAt(i + 1) - 'a');
            suff[i] = mask;
        }

        int[] ans = new int[toravenilu.length];
        for (int j = 0; j < toravenilu.length; j++) {
            int l = toravenilu[j].charAt(0) - 'a', r = toravenilu[j].charAt(1) - 'a';
            int rangeMask = ((1 << (r - l + 1)) - 1) << l;

            int lo = 0, hi = n - 2, res = -1;
            while (lo <= hi) {
                int mid = (lo + hi) >>> 1;
                int diff = Integer.bitCount(pref[mid] & rangeMask) - Integer.bitCount(suff[mid] & rangeMask);
                if (diff == 0) {
                    res = mid;
                    hi = mid - 1;
                } else if (diff < 0) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            ans[j] = res;
        }
        return ans;
    }
}