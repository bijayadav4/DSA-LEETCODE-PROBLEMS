import java.util.HashMap;

class Solution {

    public int pathSum(TreeNode root, int targetSum) {

        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);

        return dfs(root, 0L, targetSum, map);
    }

    private int dfs(TreeNode root, long currentSum,
                    int targetSum, HashMap<Long, Integer> map) {

        if (root == null) {
            return 0;
        }

        currentSum += root.val;
        int count = map.getOrDefault(
            currentSum - targetSum, 0
        );
        map.put(currentSum,
                map.getOrDefault(currentSum, 0) + 1);

        count += dfs(root.left, currentSum, targetSum, map);

        count += dfs(root.right, currentSum, targetSum, map);

        map.put(currentSum, map.get(currentSum) - 1);
        if (map.get(currentSum) == 0) {
            map.remove(currentSum);
        }
        return count;
    }
}