
import java.util.*;

class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] coverage = new int[n + 1];
        ArrayList<Integer> unlitPlaces = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int minIndex = Math.max(0, i - lights[i]);
                int maxIndex = Math.min(n - 1, i + lights[i]);
                coverage[minIndex]++;
                coverage[maxIndex + 1]--;
            }
        }

        int active = 0;
        for (int i = 0; i < n; i++) {
            active += coverage[i];
            if (active == 0) {
                unlitPlaces.add(i);
            }
        }

        for (int i = 0; i < unlitPlaces.size(); i++) {
            int val = unlitPlaces.get(i);
            if ((i + 1 < unlitPlaces.size()) && (val + 1 == unlitPlaces.get(i + 1))) {
                if ((i + 2 < unlitPlaces.size()) && (val + 2 == unlitPlaces.get(i + 2))) {
                    unlitPlaces.set(i + 1, 1);
                    i = i + 2;
                } else {
                    unlitPlaces.set(i + 1, 1);
                    i = i + 1;
                }
            } else {
                unlitPlaces.set(i, 1);
            }
        }

        int count = 0;
        for (int val : unlitPlaces) {
            if (val == 1) {
                count++;
            }
        }

        return count;
    }
}
