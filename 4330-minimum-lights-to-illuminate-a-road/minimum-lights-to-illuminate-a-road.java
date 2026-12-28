class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record illumination intervals using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Sweep through the road and greedily place bulbs at dark spots
        int additionalBulbs = 0;
        int litCount = 0;
        int i = 0;

        while (i < n) {
            litCount += diff[i];

            if (litCount > 0) {
                // Position i is already illuminated
                i++;
            } else {
                // Position i is dark: place a bulb at i + 1 to cover [i, i + 1, i + 2]
                additionalBulbs++;

                // Update litCount for the skipped indices (i + 1 and i + 2)
                if (i + 1 < n) {
                    litCount += diff[i + 1];
                }
                if (i + 2 < n) {
                    litCount += diff[i + 2];
                }

                i += 3;
            }
        }

        return additionalBulbs;
    }
}
