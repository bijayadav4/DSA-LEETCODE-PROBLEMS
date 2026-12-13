class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> path = new ArrayList<>();

        dfs(root, targetSum, path, result);

        return result;
    }

    private void dfs(TreeNode root, int remainingSum,
                     List<Integer> path,
                     List<List<Integer>> result) {
        if (root == null) {
            return;
        }
        path.add(root.val);
        remainingSum -= root.val;
        if (root.left == null && root.right == null
                && remainingSum == 0) {

            result.add(new ArrayList<>(path));
        }
        dfs(root.left, remainingSum, path, result);
        dfs(root.right, remainingSum, path, result);
        path.remove(path.size() - 1);
    }
}