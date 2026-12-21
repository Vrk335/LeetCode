class Solution {
    private int best = 0;

    public int maxLength(List<String> arr) {
        // Convert each string to a bitmask; skip strings with repeated letters
        List<Integer> masks = new ArrayList<>();
        List<Integer> lengths = new ArrayList<>();

        for (String s : arr) {
            int mask = 0;
            boolean valid = true;

            for (char c : s.toCharArray()) {
                int bit = 1 << (c - 'a');
                if ((mask & bit) != 0) {
                    valid = false;
                    break;
                }
                mask |= bit;
            }

            if (valid) {
                masks.add(mask);
                lengths.add(s.length());
            }
        }

        backtrack(0, 0, 0, masks, lengths);
        return best;
    }

    private void backtrack(int index, int usedMask, int length,
                           List<Integer> masks, List<Integer> lengths) {
        best = Math.max(best, length);

        for (int i = index; i < masks.size(); i++) {
            // Only take the string if it shares no letters with what we have so far
            if ((usedMask & masks.get(i)) == 0) {
                backtrack(i + 1, usedMask | masks.get(i),
                          length + lengths.get(i), masks, lengths);
            }
        }
    }
}