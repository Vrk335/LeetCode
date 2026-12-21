class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;

        int best = 2;

        for (int i = 0; i < n; i++) {
            Map<String, Integer> slopes = new HashMap<>();

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                // Reduce the slope to lowest terms so equal slopes get equal keys
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;

                // Normalize the sign so (1,-2) and (-1,2) are the same direction
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }

                String key = dx + "/" + dy;
                int count = slopes.merge(key, 1, Integer::sum);

                // count other points on this line, plus point i itself
                best = Math.max(best, count + 1);
            }
        }

        return best;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}