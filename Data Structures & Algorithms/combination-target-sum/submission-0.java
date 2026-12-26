class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int[] candidates, int target, int index, List<Integer> current, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(current));
            return;
        }
        if (target < 0 || index == candidates.length) {
            return;
        }

        current.add(candidates[index]);
        backtrack(candidates, target - candidates[index], index, current, res);
        current.remove(current.size() - 1);

        backtrack(candidates, target, index + 1, current, res);
    }
}