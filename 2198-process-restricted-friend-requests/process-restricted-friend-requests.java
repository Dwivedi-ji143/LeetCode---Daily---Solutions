class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] ans = new boolean[requests.length];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(parent, u);
            int pv = find(parent, v);

            boolean valid = true;

            for (int[] r : restrictions) {
                int a = find(parent, r[0]);
                int b = find(parent, r[1]);

                if ((pu == a && pv == b) || (pu == b && pv == a)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv;
                ans[i] = true;
            }
        }

        return ans;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}