class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int n, int k,
                           List<Integer> current, List<List<Integer>> result) {
        // Chosen k numbers: save a copy of the current combination
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Prune: not enough numbers left to reach size k
        int needed = k - current.size();
        for (int i = start; i <= n - needed + 1; i++) {
            current.add(i);                       // choose i
            backtrack(i + 1, n, k, current, result);  // only pick larger numbers next
            current.remove(current.size() - 1);   // undo the choice
        }
    }
}