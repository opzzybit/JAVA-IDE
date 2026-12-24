import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OpzzyArrayListsTest {

    private OpzzyArrayList arrayList;

    @BeforeEach
    public void setUp() {
        arrayList = new OpzzyArrayList();
    }

    @Test
    public void testThatOpzzyArrayListExists() {
        assertNotNull(arrayList);
    }

    @Test
    public void testThatNewListStartsEmptyWithZeroSize() {
        assertTrue(arrayList.isEmpty());
        assertEquals(0, arrayList.size());
    }

    @Test
    public void testThatListCanBeCreatedWithInitialCapacity() {
        OpzzyArrayList customList = new OpzzyArrayList(5);
        assertNotNull(customList);
        assertTrue(customList.isEmpty());
        assertEquals(0, customList.size());
    }

    @Test
    public void testThatNegativeInitialCapacityThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new OpzzyArrayList(-1));
    }

    @Test
    public void testThatListCanBeCreatedFromExistingArray() {
        int[] initialNumbers = {10, 20, 30};
        OpzzyArrayList populatedList = new OpzzyArrayList(initialNumbers);

        assertEquals(3, populatedList.size());
        assertFalse(populatedList.isEmpty());
        assertEquals(10, populatedList.get(0));
        assertEquals(20, populatedList.get(1));
        assertEquals(30, populatedList.get(2));
    }

    @Test
    public void testThatNullArrayInConstructorThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> new OpzzyArrayList(null));
    }

    @Test
    public void testThatElementsCanBeAddedAndSizeIncreases() {
        assertTrue(arrayList.add(10));
        assertTrue(arrayList.add(20));
        assertTrue(arrayList.add(30));

        assertEquals(3, arrayList.size());
        assertFalse(arrayList.isEmpty());
        assertEquals(10, arrayList.get(0));
        assertEquals(20, arrayList.get(1));
        assertEquals(30, arrayList.get(2));
    }

    @Test
    public void testThatListGrowsAutomaticallyBeyondDefaultCapacity() {
        for (int number = 1; number <= 15; number++) {
            arrayList.add(number * 10);
        }

        assertEquals(15, arrayList.size());
        assertEquals(10, arrayList.get(0));
        assertEquals(150, arrayList.get(14));
    }

    @Test
    public void testThatElementCanBeAddedAtSpecificIndex() {
        arrayList.add(10);
        arrayList.add(30);
        arrayList.add(1, 20);

        assertEquals(3, arrayList.size());
        assertEquals(10, arrayList.get(0));
        assertEquals(20, arrayList.get(1));
        assertEquals(30, arrayList.get(2));
    }

    @Test
    public void testThatAddAtInvalidIndexThrowsIndexOutOfBoundsException() {
        arrayList.add(10);
        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.add(-1, 5));
        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.add(2, 5));
    }

    @Test
    public void testThatAddAllAppendsAllElementsFromArray() {
        arrayList.add(10);
        int[] extraNumbers = {20, 30, 40};

        assertTrue(arrayList.addAll(extraNumbers));
        assertEquals(4, arrayList.size());
        assertArrayEquals(new int[]{10, 20, 30, 40}, arrayList.toArray());
    }

    @Test
    public void testThatAddAllWithEmptyArrayReturnsFalse() {
        assertFalse(arrayList.addAll(new int[]{}));
        assertEquals(0, arrayList.size());
    }

    @Test
    public void testThatAddAllWithNullArrayThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> arrayList.addAll(null));
    }

    @Test
    public void testThatGetWithInvalidIndexThrowsIndexOutOfBoundsException() {
        arrayList.add(10);
        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.get(1));
    }

    @Test
    public void testThatSetReplacesElementAndReturnsOldValue() {
        arrayList.add(10);
        arrayList.add(20);

        int previousValue = arrayList.set(1, 99);
        assertEquals(20, previousValue);
        assertEquals(99, arrayList.get(1));
    }

    @Test
    public void testThatSetWithInvalidIndexThrowsIndexOutOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.set(0, 10));
    }

    @Test
    public void testThatRemoveByIndexRemovesAndShiftsElements() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);

        int removedValue = arrayList.remove(1);
        assertEquals(20, removedValue);
        assertEquals(2, arrayList.size());
        assertEquals(10, arrayList.get(0));
        assertEquals(30, arrayList.get(1));
    }

    @Test
    public void testThatRemoveWithInvalidIndexThrowsIndexOutOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.remove(0));
    }

    @Test
    public void testThatRemoveByValueRemovesFirstMatchingElement() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(20);
        arrayList.add(30);

        assertTrue(arrayList.removeByValue(20));
        assertEquals(3, arrayList.size());
        assertArrayEquals(new int[]{10, 20, 30}, arrayList.toArray());
        assertFalse(arrayList.removeByValue(99));
    }

    @Test
    public void testThatClearEmptiesTheList() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.clear();

        assertTrue(arrayList.isEmpty());
        assertEquals(0, arrayList.size());
    }

    @Test
    public void testThatContainsReturnsTrueWhenElementExistsAndFalseWhenMissing() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);

        assertTrue(arrayList.contains(20));
        assertFalse(arrayList.contains(99));
    }

    @Test
    public void testThatIndexOfReturnsFirstOccurrenceIndexAndNegativeOneWhenMissing() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(10);
        arrayList.add(30);

        assertEquals(0, arrayList.indexOf(10));
        assertEquals(-1, arrayList.indexOf(99));
    }

    @Test
    public void testThatLastIndexOfReturnsLastOccurrenceIndexAndNegativeOneWhenMissing() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(10);
        arrayList.add(30);

        assertEquals(2, arrayList.lastIndexOf(10));
        assertEquals(-1, arrayList.lastIndexOf(99));
    }

    @Test
    public void testThatToArrayReturnsExactElements() {
        arrayList.add(5);
        arrayList.add(15);
        arrayList.add(25);

        assertArrayEquals(new int[]{5, 15, 25}, arrayList.toArray());
    }

    @Test
    public void testThatSubListReturnsSliceOfElements() {
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);

        OpzzyArrayList slicedList = arrayList.subList(1, 3);
        assertEquals(2, slicedList.size());
        assertArrayEquals(new int[]{20, 30}, slicedList.toArray());
    }

    @Test
    public void testThatSubListWithInvalidRangeThrowsException() {
        arrayList.add(10);
        arrayList.add(20);

        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.subList(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> arrayList.subList(0, 5));
        assertThrows(IllegalArgumentException.class, () -> arrayList.subList(2, 1));
    }

    @Test
    public void testThatEnsureCapacityAndTrimToSizePreserveElements() {
        arrayList.ensureCapacity(25);
        arrayList.add(10);
        arrayList.add(20);
        arrayList.trimToSize();

        assertEquals(2, arrayList.size());
        assertArrayEquals(new int[]{10, 20}, arrayList.toArray());
    }
}
