import java.util.EmptyStackException;
import java.util.NoSuchElementException;

public class Opzzyqueue {
    private String[] elements;
    private int elementSize;
    private int numberOfElements;
    private int frontElement;
    private String rearElement;

    public Opzzyqueue(int elementSize) {
        elements = new String[elementSize];

        this.elementSize = elementSize;
        numberOfElements = 0;
        this.elementSize = elementSize;
    }
    public boolean isEmpty() {
      return numberOfElements == 0;
    }

    public void verification(String element) {
        if (numberOfElements == elements.length) {
            throw new IllegalStateException("Queue is full");
        }
        if (element.isBlank()) {
            throw new IllegalArgumentException("Cannot add an empty string to the queue");
        }
        if (element == null) {
            throw new NullPointerException("Value is null");
        }
    }
    public void add(String value) {
        verification(value);
        elements[numberOfElements] = value;
        numberOfElements++;
    }
    public boolean offer(String value) {
        boolean isFull = numberOfElements == elements.length;
        verification(value);
        if (isFull) {
            return false;
        }
        elements[numberOfElements] = value;
        numberOfElements++;
        return true;
    }
    public void remove() {
        if(isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        rearElement = elements[frontElement];
        elements[frontElement] = null;
        frontElement++;
        numberOfElements--;
    }
    public void poll() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        rearElement = elements[frontElement];
        elements[frontElement] = null;
        frontElement++;
        numberOfElements--;
    }
    public void element(){
        if(isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        rearElement = elements[frontElement];
    }
    public void peek(){
       if (isEmpty()) {
           throw new EmptyStackException();
       }
       rearElement = elements[frontElement];
    }

    public int getNumberOfElements() {
        return numberOfElements;
    }
    public int getElementSize() {
        return elementSize;
    }
    public String getRearElement() {
        return rearElement;
    }
}
