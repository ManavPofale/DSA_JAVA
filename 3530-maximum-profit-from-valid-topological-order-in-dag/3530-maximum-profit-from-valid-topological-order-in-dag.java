import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // prereq[v] has bit u set if there is a directed edge u -> v
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue; // Unreachable state
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                // Skip if node i is already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                // Check if all prerequisites of node i are already in mask
                if ((mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | (1 << i);
                    int nextProfit = dp[mask] + score[i] * pos;
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}