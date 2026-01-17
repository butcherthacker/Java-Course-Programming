package cp213;

/**
 * A single linked list structure of <code>Node T</code> objects. These data
 * objects must be Comparable - i.e. they must provide the compareTo method.
 * Only the <code>T</code> object contained in the priority queue is visible
 * through the standard priority queue methods. Extends the
 * <code>SingleLink</code> class.
 *
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-30
 * @param <T> this SingleList data type.
 */
public class SingleList<T extends Comparable<T>> extends SingleLink<T> {

    /**
     * Searches for the first occurrence of key in this SingleList. Private helper
     * methods - used only by other ADT methods.
     *
     * @param key The object to look for.
     * @return A pointer to the node previous to the node containing key.
     */
    private SingleNode<T> linearSearch(final T key) {

	SingleNode<T> old = null;
	SingleNode<T> current = this.front;

	while (current != null && current.getObject().compareTo(key) != 0) {
	    old = current;
	    current = current.getNext();
	}

	return old;
    }

    /**
     * Appends data to the end of this SingleList.
     *
     * @param data The object to append.
     */
    public void append(final T data) {

	SingleNode<T> previous = null;
	SingleNode<T> current = this.front;
	while (current != null) {
	    previous = current;
	    current = current.getNext();
	}

	if (previous == null) {
	    this.front = new SingleNode<>(data, null);
	} else {
	    previous.setNext(new SingleNode<>(data, null));
	}
	this.length++;

	return;
    }

    /**
     * Removes duplicates from this SingleList. The list contains one and only one
     * of each object formerly present in this SingleList. The first occurrence of
     * each object is preserved.
     */
    public void clean() {

	SingleNode<T> keyNode = this.front;
	SingleNode<T> previous = null;
	SingleNode<T> current = this.front;
	while (keyNode != null) {
	    previous = keyNode;
	    current = keyNode.getNext();
	    while (current != null) {
		if (current.getObject().compareTo(keyNode.getObject()) == 0) {
		    this.length--;
		    previous.setNext(current.getNext());
		} else {
		    previous = current;
		}
		current = current.getNext();
	    }
	    keyNode = keyNode.getNext();
	}

	return;
    }

    /**
     * Combines contents of two lists into a third. Values are alternated from the
     * origin lists into this SingleList. The origin lists are empty when finished.
     * NOTE: data must not be moved, only nodes.
     *
     * @param left  The first list to combine with this SingleList.
     * @param right The second list to combine with this SingleList.
     */
    public void combine(final SingleList<T> left, final SingleList<T> right) {

	while (left.front != null && right.front != null) {
	    this.moveFrontToFront(left);
	    this.moveFrontToFront(right);
	}
	while (left.front != null) {
	    this.moveFrontToFront(left);
	}
	while (right.front != null) {
	    this.moveFrontToFront(right);
	}
	this.reverse();

	return;
    }

    /**
     * Determines if this SingleList contains key.
     *
     * @param key The key object to look for.
     * @return true if key is in this SingleList, false otherwise.
     */
    public boolean contains(final T key) {

	boolean found = false;

	if (this.length > 0) {
	    SingleNode<T> current = this.front;

	    while (current != null && key.compareTo(current.getObject()) != 0) {
		current = current.getNext();
	    }
	    found = current != null;
	}

	return found;
    }

    /**
     * Finds the number of times key appears in list.
     *
     * @param key The object to look for.
     * @return The number of times key appears in this SingleList.
     */
    public int count(final T key) {

	int n = 0;
	SingleNode<T> current = this.front;
	while (current != null) {
	    if (current.getObject().compareTo(key) == 0) {
		n++;
	    }
	    current = current.getNext();
	}

	return n;
    }

    /**
     * Finds and returns the object in list that matches key.
     *
     * @param key The object to search for.
     * @return The object that matches key, null otherwise.
     */
    public T find(final T key) {

	T data = null;
	if (this.length > 0) {
	    final SingleNode<T> previous = this.linearSearch(key);
	    if (previous == null) {
		data = this.front.getObject();
	    } else if (previous.getNext() != null) {
		data = previous.getNext().getObject();
	    }
	}

	return data;
    }

    /**
     * Get the nth object in this SingleList.
     *
     * @param n The index of the object to return.
     * @return The nth object in this SingleList.
     * @throws ArrayIndexOutOfBoundsException if n is not a valid index.
     */
    public T get(final int n) throws ArrayIndexOutOfBoundsException {

	T data = null;
	SingleNode<T> current = this.front;
	int index = 0;
	for (index = 0; index < n && current != null; index++) {
	    current = current.getNext();
	}
	if (current == null) {
	    throw new ArrayIndexOutOfBoundsException("Invalid index.");
	} else {
	    data = current.getObject();
	}

	return data;
    }

    /**
     * Determines whether two lists are identical.
     *
     * @param source The list to compare against this SingleList.
     * @return true if this SingleList contains the same objects in the same order
     *         as source, false otherwise.
     */
    public boolean equals(final SingleList<T> source) {

	boolean isIdentical = true;
	if (this.length != source.length) {
	    isIdentical = false;
	}

	else {
	    SingleNode<T> currentThis = this.front;
	    SingleNode<T> currentThat = source.front;

	    while (currentThis != null && currentThis.getObject().compareTo(currentThat.getObject()) == 0) {
		currentThis = currentThis.getNext();
		currentThat = currentThat.getNext();
	    }
	    isIdentical = currentThis == null;
	}

	return isIdentical;
    }

    /**
     * Finds the first location of a object by key in this SingleList.
     *
     * @param key The object to search for.
     * @return The index of key in this SingleList, -1 otherwise.
     */
    public int index(final T key) {

	int i = 0;
	SingleNode<T> current = this.front;
	for (i = 0; current != null && current.getObject().compareTo(key) != 0; i++) {
	    current = current.getNext();
	}
	if (current == null) {
	    i = -1;
	}

	return i;
    }

    /**
     * Inserts object into this SingleList at index i. If i greater than the length
     * of this SingleList, append data to the end of this SingleList.
     *
     * @param i    The index to insert the new data at.
     * @param data The new object to insert into this SingleList.
     */
    public void insert(int i, final T data) {

	if (i < 0) {
	    i = this.length + i;
	}

	int n = 0;
	SingleNode<T> previous = null;
	SingleNode<T> current = this.front;

	while (n < i && current != null) {
	    previous = current;
	    current = current.getNext();
	    n++;
	}

	if (previous == null) {
	    this.front = new SingleNode<>(data, this.front);
	} else {
	    previous.setNext(new SingleNode<>(data, current));
	}
	this.length++;

	return;
    }

    /**
     * Creates an intersection of two other SingleLists into this SingleList. Copies
     * data to this SingleList. left and right SingleLists are unchanged. Values
     * from left are copied in order first, then objects from right are copied in
     * order.
     *
     * @param left  The first SingleList to create an intersection from.
     * @param right The second SingleList to create an intersection from.
     */
    public void intersection(final SingleList<T> left, final SingleList<T> right) {

	SingleNode<T> temp = left.front;

	while (temp != null) {
	    if (!this.contains(temp.getObject()) && right.contains(temp.getObject())) {
		this.prepend(temp.getObject());
	    }
	    temp = temp.getNext();
	}
	this.reverse();

	return;
    }

    /**
     * Finds the maximum object in this SingleList.
     *
     * @return The maximum object.
     */
    public T max() {

	T data = this.front.getObject();

	SingleNode<T> current = this.front.getNext();

	while (current != null) {
	    if (current.getObject().compareTo(data) > 0) {
		data = current.getObject();
	    }
	    current = current.getNext();
	}

	return data;
    }

    /**
     * Finds the minimum object in this SingleList.
     *
     * @return The minimum object.
     */
    public T min() {

	T data = this.front.getObject();
	SingleNode<T> current = this.front.getNext();

	while (current != null) {
	    if (current.getObject().compareTo(data) < 0) {
		data = current.getObject();
	    }
	    current = current.getNext();
	}
	return data;
    }

    /**
     * Inserts object into the front of this SingleList.
     *
     * @param data The object to insert into the front of this SingleList.
     */
    public void prepend(final T data) {

	this.front = new SingleNode<>(data, this.front);
	this.length++;

	return;
    }

    /**
     * Finds, removes, and returns the object in this SingleList that matches key.
     *
     * @param key The object to search for.
     * @return The object matching key, null otherwise.
     */
    public T remove(final T key) {

	T data = null;

	if (this.length > 0) {
	    final SingleNode<T> previous = this.linearSearch(key);

	    if (previous == null) {
		data = this.front.getObject();
		this.front = this.front.getNext();
	    }

	    else if (previous.getNext() != null) {
		data = previous.getNext().getObject();
		previous.setNext(previous.getNext().getNext());
	    }
	    this.length--;
	}

	return data;
    }

    /**
     * Removes the object at the front of this SingleList.
     *
     * @return The object at the front of this SingleList.
     */
    public T removeFront() {

	final T data = this.front.getObject();
	this.front = this.front.getNext();
	this.length--;

	return data;
    }

    /**
     * Finds and removes all objects in this SingleList that match key.
     *
     * @param key The object to search for.
     */
    public void removeMany(final T key) {

	SingleNode<T> previous = null;
	SingleNode<T> current = this.front;

	while (current != null) {
	    if (current.getObject().compareTo(key) == 0) {
		this.length--;
		if (previous == null) {
		    this.front = current.getNext();
		}

		else {
		    previous.setNext(current.getNext());
		}
	    } else {
		previous = current;
	    }
	    current = current.getNext();
	}

	return;
    }

    /**
     * Reverses the order of the objects in this SingleList.
     */
    public void reverse() {

	SingleNode<T> previous = null;
	SingleNode<T> current = this.front;
	SingleNode<T> temp = null;

	while (current != null) {
	    temp = current.getNext();
	    current.setNext(previous);
	    previous = current;
	    current = temp;
	}
	this.front = previous;

	return;
    }

    /**
     * Splits the contents of this SingleList into the left and right SingleLists.
     * Moves nodes only - does not move object or call the high-level methods insert
     * or remove. this SingleList is empty when done. The first half of this
     * SingleList is moved to left, and the last half of this SingleList is moved to
     * right. If the resulting lengths are not the same, left should have one more
     * object than right. Order is preserved.
     *
     * @param left  The first SingleList to move nodes to.
     * @param right The second SingleList to move nodes to.
     */
    public void split(final SingleList<T> left, final SingleList<T> right) {

	final int mid = this.length / 2 + this.length % 2;
	SingleNode<T> previous = null;
	SingleNode<T> current = this.front;

	for (int i = 0; i < mid; i++) {
	    previous = current;
	    current = current.getNext();
	}

	if (previous != null) {
	    left.front = this.front;
	    left.length = this.length / 2 + this.length % 2;
	    previous.setNext(null);
	    right.front = current;
	    right.length = this.length / 2;
	    this.front = null;
	    this.length = 0;
	}

	return;
    }

    /**
     * Splits the contents of this SingleList into the left and right SingleLists.
     * Moves nodes only - does not move object or call the high-level methods insert
     * or remove. this SingleList is empty when done. Nodes are moved alternately
     * from this SingleList to left and right. Order is preserved.
     *
     * @param left  The first SingleList to move nodes to.
     * @param right The second SingleList to move nodes to.
     */
    public void splitAlternate(final SingleList<T> left, final SingleList<T> right) {

	if (this.length == 1) {
	    left.front = this.front;
	} else if (this.length > 1) {
	    left.front = this.front;
	    this.front = this.front.getNext();
	    right.front = this.front;
	    this.front = this.front.getNext();
	    SingleNode<T> currLeft = left.front;
	    SingleNode<T> currRight = right.front;

	    while (this.front != null) {
		currLeft.setNext(front);
		currLeft = currLeft.getNext();
		this.front = this.front.getNext();

		if (this.front != null) {
		    currRight.setNext(front);
		    currRight = currRight.getNext();
		    this.front = this.front.getNext();
		}
	    }
	    currLeft.setNext(null);
	    currRight.setNext(null);
	}
	left.length = this.length / 2 + this.length % 2;
	right.length = this.length / 2;
	this.front = null;
	this.length = 0;

	return;
    }

    /**
     * Creates a union of two other SingleLists into this SingleList. Copies object
     * to this list. left and right SingleLists are unchanged. Values from left are
     * copied in order first, then objects from right are copied in order.
     *
     * @param left  The first SingleList to create a union from.
     * @param right The second SingleList to create a union from.
     */
    public void union(final SingleList<T> left, final SingleList<T> right) {

	SingleNode<T> temp = left.front;

	while (temp != null) {

	    if (!this.contains(temp.getObject())) {
		this.prepend(temp.getObject());
	    }
	    temp = temp.getNext();
	}
	temp = right.front;

	while (temp != null) {

	    if (!this.contains(temp.getObject())) {
		this.prepend(temp.getObject());
	    }
	    temp = temp.getNext();
	}
	this.reverse();

	return;
    }
}
