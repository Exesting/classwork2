public class Tree<T extends Comparable<T>> {
    private TreeNode<T> root;
    private int height;

    public Tree() {
        this.height = 0;
    }

    public Tree(TreeNode<T> root) {
        this.root = root;
        this.height = 1;
    }

    public void add(T value) {
        TreeNode<T> node = new TreeNode<>(value);

        if (this.root == null) {
            this.root = node;
            this.height = 1;
        } else {
            add(this.root, value);
        }
    }

    private void add(TreeNode<T> current, T value) {
        if (current.getValue().compareTo(value) > 0) {
            if (current.getLeft() == null) {
                current.setLeft(new TreeNode<>(value));
                height++;
            } else {
                add(current.getLeft(), value);
            }
        } else if (current.getValue().compareTo(value) <= 0) {
            if (current.getRight() == null) {
                current.setRight(new TreeNode<>(value));
                height++;
            } else {
                add(current.getRight(), value);
            }
        }
    }

    public void pre_order() {
        pre_order(root);
    }
    public void pre_order(TreeNode node) {
        if (node != null) {
            System.out.print(node.getValue());
            pre_order(node.getLeft());
            pre_order(node.getRight());
        }
    }

    public void in_order() {
        in_order(root);
    }

    public void in_order(TreeNode node) {
        if (node != null) {
            in_order(node.getLeft());
            System.out.print(node.getValue());
            in_order(node.getRight());
        }
    }

    public void post_order() {
        post_order(root);
    }

    public void post_order(TreeNode node) {
        if (node != null) {
            post_order(node.getLeft());
            post_order(node.getRight());
            System.out.println(node.getValue());
        }
    }
}