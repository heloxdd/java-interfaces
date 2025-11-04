package dataStruc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import static java.lang.Math.*;

import java.util.*;

public final class BinarySearchTree<T extends Comparable<T>> {
    private BinarySearchTree<T> left;
    private BinarySearchTree<T> right;
    private T value;
    private int size=1;

    public BinarySearchTree(T value) { // constructor for just the main value
        this.value=value;
    }
    public BinarySearchTree(List<T> values) { // constructor for a list of values
        List<T> mutableValues = new ArrayList<>(values);
        this.value=values.getFirst();
        mutableValues.removeFirst();
        this.addAll(mutableValues);
    }
    public BinarySearchTree<T> find(T amt) { // find function to search for a node
        if (this.left!=null&&amt.compareTo(this.left.value)==0) {
            return this.left;
        } else if (this.right!=null&&amt.compareTo(this.right.value)==0) {
            return this.right;
        } else if (this.left!=null&&amt.compareTo(this.value)<0) {
            return this.left.find(amt);
        } else if (this.right!=null&&amt.compareTo(this.value)>0) {
            return this.right.find(amt);
        } else {
            return this;
        }

    }
    public BinarySearchTree<T> getNextLargest() { // get the next largest node
        if (this.right!=null) {
            return this.right.getSmallest();
        } else {
            return this;
        }
    }
    public BinarySearchTree<T> getNextSmallest() { // get the next smallest node
        if (this.left!=null) {
            return this.left.getLargest();
        } else {
            return this;
        }
    }
    public BinarySearchTree<T> getRight() { // get the node to the right of this node
        return this.right;
    }
    public BinarySearchTree<T> getLeft() { // get the node to the left of this node
        return this.left;
    }
    public BinarySearchTree<T> getSmallest() { // get the smallest node attached to this node
        if (this.left!=null) {
            return this.left.getSmallest();
        } else {
            return this;
        }
    }
    public BinarySearchTree<T> getLargest() { // get the largest node attached to this node
        if (this.right!=null) {
            return this.right.getLargest();
        } else {
            return this;
        }
    }
    public void add(T value) { // add function for adding new nodes to the tree
        if (this.left==null&&value.compareTo(this.value)<0) {
            this.left=new BinarySearchTree<>(value);
        } else if (this.right==null&&value.compareTo(this.value)>=0) {
            this.right=new BinarySearchTree<>(value);
        } else if (this.left!=null&&value.compareTo(this.value)<0) {
            this.left.add(value);
        } else if (this.right!=null&&value.compareTo(this.value)>=0) {
            this.right.add(value);
        }
        this.size++;
    }
    public void addAll(@NotNull List<T> amounts) { //add function for adding a list of nodes to the tree
        for (T i:amounts) {
            this.add(i);
        }
    }
    public void remove(@NotNull T amt) { // remove function for removing nodes from the tree
        if (amt.compareTo(this.value)==0) {
            this.removeHelper();
            size--;
        } else if (this.left!=null&&amt.compareTo(this.left.value)==0) {
            if (!this.left.isLeaf()) {
                this.left.removeHelper();
                size--;
            } else {
                this.left = null;
            }
        } else if (this.right!=null&&amt.compareTo(this.right.value)==0) {
            if (!this.right.isLeaf()) {
                this.right.removeHelper();
                size--;
            } else {
                this.right=null;
            }
        } else if (this.left!=null&&amt.compareTo(value)<0) {
            this.left.remove(amt);
            size--;
        } else if (this.right!=null&&amt.compareTo(this.value)>=0) {
            this.right.remove(amt);
            size--;
        }
    }
    public void delete(T amt) { // delete function for deleting a node and its children
        if (this.left!=null&&amt.compareTo(this.left.value)==0) {
            this.left=null;
            size--;
        } else if (this.right!=null&&amt.compareTo(this.right.value)==0) {
            this.right=null;
            size--;
        } else if (this.left!=null&&amt.compareTo(this.value)<0) {
            this.left.delete(amt);
            size--;
        } else if (this.right!=null&&amt.compareTo(this.value)>=0) {
            this.right.delete(amt);
            size--;
        }
    }
    public int getSize() { // get the amount of nodes underneath and including this node 
        return size;
    }
    public int getHeight() {
        int height = 0;
        if (this.isLeaf()) {
            return 1;
        }
        if (this.left == null) {
            return this.right.getHeight()+1;
        }
        if (this.right == null) {
            return this.left.getHeight()+1;
        }
        int rightHeight = this.right.getHeight();
        int leftHeight = this.left.getHeight();
        return Math.max(rightHeight,leftHeight)+1;
    }
    public T getValue() { // get the value of this node 
        return this.value;
    }
    public @NotNull List<T> inOrder() { // return the in order layout of this node
        List<T> returner = new ArrayList<>();
        if (this.left!=null) {
            returner.addAll(this.left.inOrder());
        }
        returner.add(this.value);
        if (this.right!=null) {
            returner.addAll(this.right.inOrder());
        }
        return returner;
    } 
    public @NotNull List<T> preOrder() { // return the pre-order layout of this node
        List<T> returner = new ArrayList<>();
        returner.add(this.value);
        if (this.left!=null) {
            returner.addAll(this.left.preOrder());
        }
        if (this.right!=null) {
            returner.addAll(this.right.preOrder());
        }
        return returner;
    }
    public @NotNull List<T> postOrder() { // return the post order layout of this node
        List<T> returner = new ArrayList<>();
        if (this.left!=null) {
            returner.addAll(this.left.preOrder());
        }
        if (this.right!=null) {
            returner.addAll(this.right.preOrder());
        }
        returner.add(this.value);
        return returner;
    }
    public boolean isLeaf() { // returns if the node is a leaf
        return this.left==null&&this.right==null;
    }
    private @Nullable BinarySearchTree<T> removeHelper() { // removes stuff
        if (this.isLeaf()) {
            return null;
        }
        if (this.left!=null) {
            this.value=this.left.value;
            this.left=this.left.removeHelper();
            return this;
        }
        this.value=this.right.value;
        this.right=this.right.removeHelper();
        return this;
    }
    @Override public String toString() { // override function to convert a node to a string 
        return this.preOrder().toString();
    }
}