class Solution {
    public void flatten(TreeNode root) {
        TreeNode current = root;

        while (current != null) {
            if (current.left != null) {
                TreeNode predecessor = current.left;

                // Find the rightmost node of the left subtree
                while (predecessor.right != null) {
                    predecessor = predecessor.right;
                }

                // Connect the original right subtree
                predecessor.right = current.right;

                // Move the left subtree to the right
                current.right = current.left;
                current.left = null;
            }

            current = current.right;
        }
    }
}