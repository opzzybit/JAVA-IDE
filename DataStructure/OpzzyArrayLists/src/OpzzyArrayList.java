public class OpzzyArrayList {
    private static final int DEFAULT_CAPACITY = 10;
    private int[] elements;
    private int size;

    public OpzzyArrayList() {
        this.elements = new int[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public OpzzyArrayList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Invalid capacity");
        }
        this.elements = new int[initialCapacity];
        this.size = 0;
    }

    public OpzzyArrayList(int[] initialElements) {
        if (initialElements == null) {
            throw new NullPointerException("Array cannot be null");
        }
        this.elements = new int[initialElements.length];
        for (int index = 0; index < initialElements.length; index++) {
            this.elements[index] = initialElements[index];
        }
        this.size = initialElements.length;
    }

    private void grow(int minCapacity) {
        int oldCapacity = elements.length;
        int newCapacity = oldCapacity + (oldCapacity >> 1);
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        int[] newArray = new int[newCapacity];
        for (int index = 0; index < size; index++) {
            newArray[index] = elements[index];
        }
        elements = newArray;
    }

    public void ensureCapacity(int minCapacity) {
        if (minCapacity > elements.length) {
            grow(minCapacity);
        }
    }

    public void trimToSize() {
        if (size < elements.length) {
            int[] trimmed = new int[size];
            for (int index = 0; index < size; index++) {
                trimmed[index] = elements[index];
            }
            elements = trimmed;
        }
    }

    public boolean add(int value) {
        ensureCapacity(size + 1);
        elements[size] = value;
        size++;
        return true;
    }

    public void add(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        ensureCapacity(size + 1);
        for (int moveElement = size; moveElement > index; moveElement--) {
            elements[moveElement] = elements[moveElement - 1];
        }
        elements[index] = value;
        size++;
    }

    public boolean addAll(int[] values) {
        if (values == null) {
            throw new NullPointerException("Array cannot be null");
        }
        if (values.length == 0) {
            return false;
        }
        ensureCapacity(size + values.length);
        for (int indexValue = 0; indexValue < values.length; indexValue++) {
            elements[size] = values[indexValue];
            size++;
        }
        return true;
    }

    public int get(int index) {
        checkIndex(index);
        return elements[index];
    }

    public int set(int index, int value) {
        checkIndex(index);
        int oldValue = elements[index];
        elements[index] = value;
        return oldValue;
    }

    public int remove(int index) {
        checkIndex(index);
        int removedValue = elements[index];
        for (int moveElement = index; moveElement < size - 1; moveElement++) {
            elements[moveElement] = elements[moveElement + 1];
        }
        elements[size - 1] = 0;
        size--;
        return removedValue;
    }

    public boolean removeByValue(int value) {
        int index = indexOf(value);
        if (index != -1) {
            remove(index);
            return true;
        }
        return false;
    }

    public void clear() {
        for (int index = 0; index < size; index++) {
            elements[index] = 0;
        }
        size = 0;
    }

    public boolean contains(int value) {
        return indexOf(value) >= 0;
    }

    public int indexOf(int value) {
        for (int index = 0; index < size; index++) {
            if (elements[index] == value) {
                return index;
            }
        }
        return -1;
    }

    public int lastIndexOf(int value) {
        for (int index = size - 1; index >= 0; index--) {
            if (elements[index] == value) {
                return index;
            }
        }
        return -1;
    }

    public int[] toArray() {
        int[] array = new int[size];
        for (int index = 0; index < size; index++) {
            array[index] = elements[index];
        }
        return array;
    }

    public OpzzyArrayList subList(int fromIndex, int toIndex) {
        if (fromIndex < 0 || toIndex > size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("Invalid range");
        }
        OpzzyArrayList sub = new OpzzyArrayList(toIndex - fromIndex);
        for (int index = fromIndex; index < toIndex; index++) {
            sub.add(elements[index]);
        }
        return sub;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
    }
}
