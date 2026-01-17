package cp213;

/**
 * Implements an AVL (Adelson-Velsky Landis) tree. Extends BST.
 *
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @author David Brown
 * @version 2024-11-14
 */
public class AVL<T extends Comparable<T>> extends BST<T> {

    /**
     * Returns the balance data of node. If greater than 1, then left heavy, if less
     * than -1, then right heavy. If in the range -1 to 1 inclusive, the node is
     * balanced. Used to determine whether to rotate a node upon insertion.
     *
     * @param node The TreeNode to analyze for balance.
     * @return A balance number.
     */
    private int balance(final TreeNode<T> node) {

	return this.nodeHeight(node.getLeft()) - this.nodeHeight(node.getRight());
    }

    /**
     * Rebalances the current node if its children are not balanced.
     *
     * @param node the node to rebalance
     * @return replacement for the rebalanced node
     */
    private TreeNode<T> rebalance(TreeNode<T> node) {

	int balanced = balance(node);

	if (balanced > 1) {
	    if (balance(node.getLeft()) >= 0) {
		node = rotateRight(node);

	    }

	    else {
		node.setLeft(rotateLeft(node.getLeft()));
		node = rotateRight(node);
	    }

	}

	else if (balanced < -1) {
	    if (balance(node.getRight()) <= 0) {
		node = rotateLeft(node);
	    }

	    else {
		node.setRight(rotateRight(node.getRight()));
		node = rotateLeft(node);
	    }
	}

	return node;
    }

    /**
     * Performs a left rotation around node.
     *
     * @param node The subtree to rotate.
     * @return The new root of the subtree.
     */
    private TreeNode<T> rotateLeft(final TreeNode<T> node) {

	final TreeNode<T> temp = node.getRight();
	node.setRight(temp.getLeft());
	temp.setLeft(node);
	node.updateHeight();

	return temp;
    }

    /**
     * Performs a right rotation around node.
     *
     * @param node The subtree to rotate.
     * @return The new root of the subtree.
     */
    private TreeNode<T> rotateRight(final TreeNode<T> node) {

	final TreeNode<T> temp = node.getLeft();
	node.setLeft(temp.getRight());
	temp.setRight(node);
	node.updateHeight();

	return temp;

    }

    /**
     * Auxiliary method for insert. Inserts data into this AVL. Same as BST
     * insertion with addition of rebalance of nodes.
     *
     * @param node The current node (TreeNode).
     * @param data Data to be inserted into the node.
     * @return The inserted node.
     */
    @Override
    protected TreeNode<T> insertAux(TreeNode<T> node, final CountedData<T> data) {
	int balance = 0;

	if (node == null) {
	    node = new TreeNode<T>(data);
	    this.size++;
	    data.incrementCount();

	} else {
	    final int result = node.getData().compareTo(data);
	    if (result > 0) {
		node.setLeft(this.insertAux(node.getLeft(), data));
		node.updateHeight();
		balance = this.balance(node);

		if (balance > 1 && this.balance(node.getLeft()) >= 0) {
		    node = this.rotateRight(node);
		} else if (balance > 1 && this.balance(node.getLeft()) < 0) {
		    node.setLeft(this.rotateLeft(node.getLeft()));
		    node = this.rotateRight(node);
		}
	    } else if (result < 0) {
		node.setRight(this.insertAux(node.getRight(), data));
		node.updateHeight();
		balance = this.balance(node);

		if (balance < -1 && this.balance(node.getRight()) <= 0) {
		    node = this.rotateLeft(node);
		} else if (balance < -1 && this.balance(node.getRight()) > 0) {
		    node.setRight(this.rotateRight(node.getRight()));
		    node = this.rotateLeft(node);
		}
	    } else {
		this.size++;
	    }
	}
	node.updateHeight();
	return node;
    }

    /**
     * Auxiliary method for valid. Determines if a subtree based on node is a valid
     * subtree. An AVL must meet the BST validation conditions, and additionally be
     * balanced in all its subtrees - i.e. the difference in height between any two
     * children must be no greater than 1.
     *
     * @param node The root of the subtree to test for validity.
     * @return true if the subtree base on node is valid, false otherwise.
     */
    @Override
    protected boolean isValidAux(final TreeNode<T> node, TreeNode<T> minNode, TreeNode<T> maxNode) {

	boolean is_valid = false;
	if (node == null) {
	    is_valid = true;
	}

	else {
	    if (Math.max(this.nodeHeight(node.getLeft()), this.nodeHeight(node.getRight())) != node.getHeight() - 1) {
		is_valid = false;
	    } else if (Math.abs(this.nodeHeight(node.getLeft()) - this.nodeHeight(node.getRight())) > 1) {
		is_valid = false;
	    } else if (node.getLeft() != null && node.getLeft().getData().compareTo(node.getData()) >= 0
		    || node.getRight() != null && node.getRight().getData().compareTo(node.getData()) <= 0) {
		is_valid = false;
	    } else {
		is_valid = this.isValidAux(node.getLeft(), minNode, maxNode)
			&& this.isValidAux(node.getRight(), minNode, maxNode);
	    }
	}

	return is_valid;
    }

    /**
     * Determines whether two AVLs are identical.
     *
     * @param target The AVL to compare this AVL against.
     * @return true if this AVL and target contain nodes that match in position,
     *         data, count, and height, false otherwise.
     */
    public boolean equals(final AVL<T> target) {
	return super.equals(target);
    }

    /**
     * Auxiliary method for remove. Removes data from this BST. Same as BST removal
     * with addition of rebalance of nodes.
     *
     * @param node The current node (TreeNode).
     * @param data Data to be removed from the tree.
     * @return The replacement node.
     */
    @Override
    protected TreeNode<T> removeAux(TreeNode<T> node, final CountedData<T> data) {

	if (node == null) {
	    return null;
	}

	final int result = data.compareTo(node.getData());

	if (result < 0) {
	    node.setLeft(removeAux(node.getLeft(), data));
	} else if (result > 0) {
	    node.setRight(removeAux(node.getRight(), data));
	} else {
	    if (node.getLeft() == null) {
		return node.getRight();
	    } else if (node.getRight() == null) {
		return node.getLeft();
	    } else {
		TreeNode<T> alpha = node;
		TreeNode<T> beta = node.getRight();

		while (beta.getLeft() != null) {
		    alpha = beta;
		    beta = beta.getLeft();
		}

		if (alpha != node) {
		    alpha.setLeft(beta.getRight());
		    beta.setRight(node.getRight());
		}

		beta.setLeft(node.getLeft());
		node = beta;
	    }
	}

	node.updateHeight();

	return rebalance(node);
    }

}
