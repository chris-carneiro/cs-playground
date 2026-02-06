package io.days.lib.tree;

public class TreeNode {
    public int value;
    public TreeNode left;
    public TreeNode right;
    public int count = 1;

    public TreeNode(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{")
                .append("value=")
                .append(value);
        if (count > 1) {
            sb.append(", count=")
                    .append(count);
        }
        if (left != null) {
            sb.append(", left=").append(left);
        }
        if (right != null) {
            sb.append(", right=").append(right);
        }
        return sb.append("}").toString();
    }
}
