The Binary Search Tree is a tree with
the ability to automatically place an item in the tree.
Here are the methods:
    public BinarySearchTree(T value) is a constructor for making the tree with a root value chosen by the user.
    public BinarySearchTree(List<T> values) is a constructor for creating the tree with a list of inputs, the first being the root.
    public BinarySearchTree<T> find(T amt) is a find method returning a node with the value of the parameter.
    public BinarySearchTree<T> getNextLargest() is a method to find the node that is the next largest (the smallest node attached to the right value).
    public BinarySearchTree<T> getNextSmallest() is a method to find the node that is the next smallest (the largest node attached to the left value).
    public BinarySearchTree<T> getRight() gets the node to the right of the current node.
    public BinarySearchTree<T> getLeft() gets the node to the left of the current node.
    public BinarySearchTree<T> getSmallest() gets the smallest node attached to the current node.
    public BinarySearchTree<T> getLargest() gets the largest node attached to the current node.
    public void add(T value) adds a new node with the value of the parameter.
    public void addAll(@NotNull List<T> amounts) adds a list of values to the tree.
    public void remove(T amt) removes a value from the tree and shifts the tree up.
    public void delete(T amt) deletes a value and all of its children.
    public int getSize() returns the size of the tree.
    public int getHeight() returns the height of the tree.
    public T getValue() returns the value of the current node.
    public List<T> inOrder() returns a list of the nodes in the in-order format.
    public List<T> preOrder() returns a list of the nodes in the pre-order format.
    public List<T> postOrder() returns a list of the nodes in the post-order format.
    public boolean isLeaf() returns if the current node is a leaf (has no children).
    @Override public String toString() returns a string of the tree in pre-order.

The Statistics Interface is an interface with
many methods, including central tendencies and
dispersion measurements.
Here are the methods:
    static double mean(List<? extends Number> dataset) returns the mean of a list of numbers.
    static double median(List<? extends Number> dataset) returns the median of a list of numbers.
    static double mode(List<? extends Number> dataset) returns the mode of a list of numbers.
    static double modeAmount(List<? extends Number> dataset) returns the amount of numbers that were in the mode (ex. 2, 5, 6, 5, 5 would return 3).
    static double largest(List<? extends Number> dataset) returns the largest value in a list of numbers.
    static double smallest(List<? extends Number> dataset) returns the smallest value in a list of numbers.
    static double firstQuartile(List<? extends Number> dataset) returns the first quartile in a list of numbers.
    static double thirdQuartile(List<? extends Number> dataset) returns the third quartile in a list of numbers.
    static double percentile(List<? extends Number> dataset, double percent) returns a given percentile to find in a list of numbers.
    static double range(List<? extends Number> dataset) returns the range (largest value minus smallest value) of a list of numbers.
    static double interQuartileRange(List<? extends Number> dataset) returns the interquartile range (third quartile minus first quartile) of a list of numbers.
    static HashMap<Double, Integer> getFrequencies(List<? extends Number> dataset) returns the frequency table in a list of numbers.
