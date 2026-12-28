public class OpzzyArrayList {
    private int[] elements;
    private int size;
    private int numberOfElements;

    public OpzzyArrayList(int listSize) {
        if (listSize <= 0) {
            throw new IllegalArgumentException("List size must be greater than zero");
        }
        this.elements = new int[listSize];
        this.size = listSize;
        this.numberOfElements = 0;
    }

    public OpzzyArrayList(int[] initialElements) {
        if (initialElements == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (initialElements.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        this.elements = new int[initialElements.length];
        for (int index = 0; index < initialElements.length; index++) {
            this.elements[index] = initialElements[index];
        }
        this.size = initialElements.length;
        this.numberOfElements = initialElements.length;
    }

    public void ensureCapacity(int minCapacity) {
        if (minCapacity > size) {
            int[] expandedArray = new int[minCapacity];
            for (int index = 0; index < numberOfElements; index++) {
                expandedArray[index] = elements[index];
            }
            elements = expandedArray;
            size = minCapacity;
        }
    }

    public void trimToSize() {
        if (numberOfElements < size) {
            int[] trimmedArray = new int[numberOfElements];
            for (int index = 0; index < numberOfElements; index++) {
                trimmedArray[index] = elements[index];
            }
            elements = trimmedArray;
            size = numberOfElements;
        }
    }

    public boolean add(int value) {
        if (numberOfElements < size) {
            elements[numberOfElements] = value;
            numberOfElements++;
            return true;
        } else {
            throw new IllegalArgumentException("List overflow");
        }
    }

    public void add(int index, int value) {
        if (index < 0 || index > numberOfElements) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        if (numberOfElements >= size) {
            throw new IllegalArgumentException("List overflow");
        }
        for (int position = numberOfElements; position > index; position--) {
            elements[position] = elements[position - 1];
        }
        elements[index] = value;
        numberOfElements++;
    }

    public boolean addAll(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (values.length == 0) {
            return false;
        }
        for (int index = 0; index < values.length; index++) {
            add(values[index]);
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
        for (int position = index; position < numberOfElements - 1; position++) {
            elements[position] = elements[position + 1];
        }
        elements[numberOfElements - 1] = 0;
        numberOfElements--;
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
        for (int index = 0; index < numberOfElements; index++) {
            elements[index] = 0;
        }
        numberOfElements = 0;
    }

    public boolean contains(int value) {
        return indexOf(value) >= 0;
    }

    public int indexOf(int value) {
        for (int index = 0; index < numberOfElements; index++) {
            if (elements[index] == value) {
                return index;
            }
        }
        return -1;
    }

    public int lastIndexOf(int value) {
        for (int index = numberOfElements - 1; index >= 0; index--) {
            if (elements[index] == value) {
                return index;
            }
        }
        return -1;
    }

    public int[] toArray() {
        int[] resultArray = new int[numberOfElements];
        for (int index = 0; index < numberOfElements; index++) {
            resultArray[index] = elements[index];
        }
        return resultArray;
    }

    public OpzzyArrayList subList(int fromIndex, int toIndex) {
        if (fromIndex < 0 || toIndex > numberOfElements) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("Invalid range");
        }
        OpzzyArrayList slicedList = new OpzzyArrayList(toIndex - fromIndex);
        for (int index = fromIndex; index < toIndex; index++) {
            slicedList.add(elements[index]);
        }
        return slicedList;
    }

    public int size() {
        return numberOfElements;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= numberOfElements) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
    }
}
