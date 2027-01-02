/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Map<Integer, TreeMap<Integer,List<Integer>>> columnMap = new TreeMap<>();
        dfs(root,0,0, columnMap);

        List<List<Integer>> result = new ArrayList<>();
        for(TreeMap<Integer,List<Integer>> rows : columnMap.values()){
            List<Integer> column = new ArrayList<>();
            for(List<Integer> cells : rows.values()){
                Collections.sort(cells);
                column.addAll(cells);
            }
            result.add(column);
        }
        return result;
    }
    private void dfs(TreeNode node, int col, int row, Map<Integer, TreeMap<Integer,List<Integer>>>columnMap){
    if(node == null) return;

    columnMap.putIfAbsent(col, new TreeMap<>());
    columnMap.get(col).putIfAbsent(row, new ArrayList<>());
    columnMap.get(col).get(row).add(node.val);

    dfs(node.left, col -1, row + 1, columnMap);
    dfs(node.right, col +1, row +1, columnMap);
    }
}