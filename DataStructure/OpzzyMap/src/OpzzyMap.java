public class OpzzyMap {
    private int[] keys;
    private int[] values;
    private int size;
    private int numberOfEntries;

    public OpzzyMap(int mapSize) {
        if (mapSize <= 0) {
            throw new IllegalArgumentException("Map size must be greater than zero");
        }
        this.keys = new int[mapSize];
        this.values = new int[mapSize];
        this.size = mapSize;
        this.numberOfEntries = 0;
    }


    public void put(int key, int value) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (keys[index] == key) {
                values[index] = value;
                return;
            }
        }

        if (numberOfEntries < size) {
            keys[numberOfEntries] = key;
            values[numberOfEntries] = value;
            numberOfEntries++;
        } else {
            throw new IllegalArgumentException("Map overflow");
        }
    }

    public int get(int key) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (keys[index] == key) {
                return values[index];
            }
        }
        throw new IllegalArgumentException("Key not found");
    }

    public void remove(int key) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (keys[index] == key) {
                for (int moveElement = index; moveElement < numberOfEntries - 1; moveElement++) {
                    keys[moveElement] = keys[moveElement + 1];
                    values[moveElement] = values[moveElement + 1];
                }
                keys[numberOfEntries - 1] = 0;
                values[numberOfEntries - 1] = 0;
                numberOfEntries--;
                return;
            }
        }
        throw new IllegalArgumentException("Key not found");
    }

    public boolean containsKey(int key) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (keys[index] == key) {
                return true;
            }
        }
        return false;
    }

    public boolean containsValue(int value) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (values[index] == value) {
                return true;
            }
        }
        return false;
    }

    public void replace(int key, int newValue) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (keys[index] == key) {
                values[index] = newValue;
                return;
            }
        }
        throw new IllegalArgumentException("Key not found");
    }

    public void putIfAbsent(int key, int value) {
        if (!containsKey(key)) {
            put(key, value);
        }
    }

    public int getOrDefault(int key, int defaultValue) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (keys[index] == key) {
                return values[index];
            }
        }
        return defaultValue;
    }

    public void putAll(OpzzyMap otherMap) {
        for (int index = 0; index < otherMap.numberOfEntries; index++) {
            put(otherMap.keys[index], otherMap.values[index]);
        }
    }

    public int[] keySet() {
        int[] keyArray = new int[numberOfEntries];
        for (int index = 0; index < numberOfEntries; index++) {
            keyArray[index] = keys[index];
        }
        return keyArray;
    }

    public int[] values() {
        int[] valueArray = new int[numberOfEntries];
        for (int index = 0; index < numberOfEntries; index++) {
            valueArray[index] = values[index];
        }
        return valueArray;
    }

    public int[][] entrySet() {
        int[][] entryArray = new int[numberOfEntries][2];
        for (int index = 0; index < numberOfEntries; index++) {
            entryArray[index][0] = keys[index];
            entryArray[index][1] = values[index];
        }
        return entryArray;
    }

    public boolean equals(OpzzyMap otherMap) {
        if (otherMap == null) {
            throw new IllegalArgumentException("Map cannot be null");
        }
        if (this.numberOfEntries != otherMap.numberOfEntries) {
            throw new IllegalArgumentException("Maps do not have the same size");
        }

        for (int index = 0; index < numberOfEntries; index++) {
            if (!otherMap.containsKey(keys[index]) || otherMap.get(keys[index]) != values[index]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int code = 0;
        for (int index = 0; index < numberOfEntries; index++) {
            code += keys[index] + values[index];
        }
        return code;
    }

    public String forEach() {
        String result = "";
        for (int index = 0; index < numberOfEntries; index++) {
            result += keys[index] + "=" + values[index] + " ";
        }
        return result.trim();
    }

    public void replaceAll(int amountToAdd) {
        for (int index = 0; index < numberOfEntries; index++) {
            values[index] = values[index] + amountToAdd;
        }
    }

    public int computeIfAbsent(int key, int newValue) {
        if (!containsKey(key)) {
            put(key, newValue);
            return newValue;
        }
        return get(key);
    }

    public int computeIfPresent(int key, int newValue) {
        if (containsKey(key)) {
            put(key, newValue);
            return newValue;
        }
        throw new IllegalArgumentException("Key not found");
    }

    public int compute(int key, int newValue) {
        put(key, newValue);
        return get(key);
    }

    public int merge(int key, int value) {
        if (!containsKey(key)) {
            put(key, value);
            return value;
        }
        int combinedValue = get(key) + value;
        put(key, combinedValue);
        return combinedValue;
    }

    public void clear() {
        for (int index = 0; index < numberOfEntries; index++) {
            keys[index] = 0;
            values[index] = 0;
        }
        numberOfEntries = 0;
    }

    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    public int getSize() {
        return size;
    }

    public int getNumberOfEntries() {
        return numberOfEntries;
    }
}
