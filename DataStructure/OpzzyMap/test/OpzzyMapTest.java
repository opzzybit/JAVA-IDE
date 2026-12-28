import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OpzzyMapTest {

    private OpzzyMap map;

    @BeforeEach
    public void setUp() {
        map = new OpzzyMap(4);
    }

    @Test
    public void testThatOpzzyMapExists() {
        assertNotNull(map);
    }

    @Test
    public void testThatNewMapStartsEmptyWithZeroEntries() {
        assertTrue(map.isEmpty());
        assertEquals(0, map.getNumberOfEntries());
        assertEquals(4, map.getSize());
    }

    @Test
    public void testThatInvalidMapSizeThrowsIllegalArgumentException() {
        IllegalArgumentException negativeError = assertThrows(IllegalArgumentException.class, () -> new OpzzyMap(-1));
        System.err.println(negativeError.getMessage());
        assertEquals("Map size must be greater than zero", negativeError.getMessage());

        IllegalArgumentException zeroError = assertThrows(IllegalArgumentException.class, () -> new OpzzyMap(0));
        System.err.println(zeroError.getMessage());
        assertEquals("Map size must be greater than zero", zeroError.getMessage());
    }


    @Test
    public void testThatEntriesCanBePutAndRetrievedByKey() {
        map.put(1, 100);
        map.put(2, 200);

        assertFalse(map.isEmpty());
        assertEquals(2, map.getNumberOfEntries());
        assertEquals(100, map.get(1));
        assertEquals(200, map.get(2));
    }

    @Test
    public void testThatPuttingExistingKeyUpdatesValueWithoutIncreasingEntryCount() {
        map.put(1, 100);
        map.put(1, 500);

        assertEquals(1, map.getNumberOfEntries());
        assertEquals(500, map.get(1));
    }

    @Test
    public void testThatPuttingBeyondMapCapacityThrowsIllegalArgumentException() {
        map.put(1, 100);
        map.put(2, 200);
        map.put(3, 300);
        map.put(4, 400);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.put(5, 500));
        System.err.println(error.getMessage());
        assertEquals("Map overflow", error.getMessage());
    }

    @Test
    public void testThatGetWithMissingKeyThrowsIllegalArgumentException() {
        map.put(1, 100);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.get(99));
        System.err.println(error.getMessage());
        assertEquals("Key not found", error.getMessage());
    }

    @Test
    public void testThatRemoveDeletesKeyAndShiftsRemainingEntries() {
        map.put(1, 100);
        map.put(2, 200);
        map.put(3, 300);

        map.remove(2);

        assertEquals(2, map.getNumberOfEntries());
        assertFalse(map.containsKey(2));
        assertEquals(100, map.get(1));
        assertEquals(300, map.get(3));
    }

    @Test
    public void testThatRemoveWithMissingKeyThrowsIllegalArgumentException() {
        map.put(1, 100);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.remove(99));
        System.err.println(error.getMessage());
        assertEquals("Key not found", error.getMessage());
    }

    @Test
    public void testThatContainsKeyReturnsTrueWhenKeyExistsAndFalseWhenMissing() {
        map.put(10, 1000);

        assertTrue(map.containsKey(10));
        assertFalse(map.containsKey(20));
    }

    @Test
    public void testThatContainsValueReturnsTrueWhenValueExistsAndFalseWhenMissing() {
        map.put(10, 1000);

        assertTrue(map.containsValue(1000));
        assertFalse(map.containsValue(2000));
    }

    @Test
    public void testThatReplaceUpdatesValueForExistingKey() {
        map.put(1, 100);
        map.replace(1, 900);

        assertEquals(900, map.get(1));
    }

    @Test
    public void testThatReplaceWithMissingKeyThrowsIllegalArgumentException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.replace(99, 900));
        System.err.println(error.getMessage());
        assertEquals("Key not found", error.getMessage());
    }

    @Test
    public void testThatPutIfAbsentAddsOnlyWhenKeyIsMissing() {
        map.put(1, 100);

        map.putIfAbsent(1, 999);
        map.putIfAbsent(2, 200);

        assertEquals(2, map.getNumberOfEntries());
        assertEquals(100, map.get(1));
        assertEquals(200, map.get(2));
    }

    @Test
    public void testThatPutIfAbsentWhenMapIsFullThrowsIllegalArgumentException() {
        map.put(1, 100);
        map.put(2, 200);
        map.put(3, 300);
        map.put(4, 400);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.putIfAbsent(5, 500));
        System.err.println(error.getMessage());
        assertEquals("Map overflow", error.getMessage());
    }

    @Test
    public void testThatGetOrDefaultReturnsMappedValueOrDefaultWhenMissing() {
        map.put(1, 100);

        assertEquals(100, map.getOrDefault(1, -1));
        assertEquals(-1, map.getOrDefault(99, -1));
    }

    @Test
    public void testThatPutAllCopiesAllEntriesFromAnotherMap() {
        map.put(1, 100);

        OpzzyMap extraMap = new OpzzyMap(2);
        extraMap.put(2, 200);
        extraMap.put(3, 300);

        map.putAll(extraMap);

        assertEquals(3, map.getNumberOfEntries());
        assertEquals(100, map.get(1));
        assertEquals(200, map.get(2));
        assertEquals(300, map.get(3));
    }

    @Test
    public void testThatPutAllExceedingCapacityThrowsIllegalArgumentException() {
        map.put(1, 100);
        map.put(2, 200);

        OpzzyMap extraMap = new OpzzyMap(3);
        extraMap.put(3, 300);
        extraMap.put(4, 400);
        extraMap.put(5, 500);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.putAll(extraMap));
        System.err.println(error.getMessage());
        assertEquals("Map overflow", error.getMessage());
    }

    @Test
    public void testThatKeySetAndValuesReturnExactArrays() {
        map.put(1, 100);
        map.put(2, 200);

        assertArrayEquals(new int[]{1, 2}, map.keySet());
        assertArrayEquals(new int[]{100, 200}, map.values());
    }

    @Test
    public void testThatEntrySetReturnsKeyValuePairsAs2DArray() {
        map.put(1, 100);
        map.put(2, 200);

        int[][] entries = map.entrySet();

        assertEquals(2, entries.length);
        assertArrayEquals(new int[]{1, 100}, entries[0]);
        assertArrayEquals(new int[]{2, 200}, entries[1]);
    }

    @Test
    public void testThatEqualsReturnsTrueForMapsWithSameEntriesRegardlessOfOrder() {
        map.put(1, 100);
        map.put(2, 200);

        OpzzyMap secondMap = new OpzzyMap(4);
        secondMap.put(2, 200);
        secondMap.put(1, 100);

        assertTrue(map.equals(secondMap));
    }

    @Test
    public void testThatEqualsReturnsFalseWhenValuesDiffer() {
        map.put(1, 100);
        map.put(2, 200);

        OpzzyMap secondMap = new OpzzyMap(4);
        secondMap.put(1, 100);
        secondMap.put(2, 999);

        assertFalse(map.equals(secondMap));
    }

    @Test
    public void testThatEqualsWithNullMapThrowsIllegalArgumentException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.equals(null));
        System.err.println(error.getMessage());
        assertEquals("Map cannot be null", error.getMessage());
    }

    @Test
    public void testThatEqualsWithDifferentNumberOfEntriesThrowsIllegalArgumentException() {
        map.put(1, 100);

        OpzzyMap secondMap = new OpzzyMap(4);
        secondMap.put(1, 100);
        secondMap.put(2, 200);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.equals(secondMap));
        System.err.println(error.getMessage());
        assertEquals("Maps do not have the same size", error.getMessage());
    }

    @Test
    public void testThatHashCodeMatchesForEqualMaps() {
        map.put(1, 100);
        map.put(2, 200);

        OpzzyMap secondMap = new OpzzyMap(4);
        secondMap.put(2, 200);
        secondMap.put(1, 100);

        assertEquals(map.hashCode(), secondMap.hashCode());
    }

    @Test
    public void testThatForEachFormatsAllKeyValuePairs() {
        map.put(1, 100);
        map.put(2, 200);

        assertEquals("1=100 2=200", map.forEach());
    }

    @Test
    public void testThatForEachOnEmptyMapReturnsEmptyString() {
        assertEquals("", map.forEach());
    }

    @Test
    public void testThatReplaceAllAddsAmountToEveryValue() {
        map.put(1, 100);
        map.put(2, 200);

        map.replaceAll(50);

        assertEquals(150, map.get(1));
        assertEquals(250, map.get(2));
    }

    @Test
    public void testThatComputeIfAbsentInsertsWhenMissingAndKeepsExistingWhenPresent() {
        map.put(1, 100);

        assertEquals(100, map.computeIfAbsent(1, 500));
        assertEquals(200, map.computeIfAbsent(2, 200));
        assertEquals(2, map.getNumberOfEntries());
    }

    @Test
    public void testThatComputeIfPresentUpdatesExistingKeyAndThrowsWhenMissing() {
        map.put(1, 100);

        assertEquals(400, map.computeIfPresent(1, 400));
        assertEquals(400, map.get(1));

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> map.computeIfPresent(99, 300));
        System.err.println(error.getMessage());
        assertEquals("Key not found", error.getMessage());
    }

    @Test
    public void testThatComputeInsertsOrUpdatesEntry() {
        assertEquals(100, map.compute(1, 100));
        assertEquals(250, map.compute(1, 250));
        assertEquals(1, map.getNumberOfEntries());
    }

    @Test
    public void testThatMergeInsertsWhenMissingAndSumsValuesWhenPresent() {
        assertEquals(100, map.merge(1, 100));
        assertEquals(150, map.merge(1, 50));
        assertEquals(150, map.get(1));
    }

    @Test
    public void testThatClearRemovesAllEntries() {
        map.put(1, 100);
        map.put(2, 200);

        map.clear();

        assertTrue(map.isEmpty());
        assertEquals(0, map.getNumberOfEntries());
        assertFalse(map.containsKey(1));
    }
}
