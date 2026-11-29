public class OpzzySet {
    private int[]  set;
    private int size;
    private int numberOfSets;

    public OpzzySet(int Setsize) {
        set = new int[Setsize];
        this.size = Setsize;
        this.numberOfSets = 0;
    }

    public void add(int value) {
        for (int index = 0; index < numberOfSets; index++) {
            if (set[index] == value) {
                return;
            }
        }

        if (numberOfSets < size) {
            set[numberOfSets] = value;
            numberOfSets++;
        }
        else{
            throw new IllegalArgumentException("set overflow");
        }
    }

    public void remove(int value){
        for (int index = 0; index < numberOfSets; index++) {
            if (set[index] == value) {
                for (int moveElement = index; moveElement < numberOfSets -1; moveElement++) {
                    set[moveElement] = set[moveElement + 1];
                }
                set[numberOfSets-1] = 0;
                numberOfSets--;
                return;
            }
        }
        throw new IllegalArgumentException("Element not found");
    }

    public boolean contains(int value) {
        for (int index = 0; index < numberOfSets; index++) {
            if (set[index] == value) {
                return true;
            }
        }
        return false;
    }

    public int[] toArray() {
        int[] array = new int[numberOfSets];
        for (int index = 0; index < numberOfSets; index++) {
            array[index] = set[index];
        }
        return array;
    }

    public boolean containAll(int[] value){
        for (int indexValue = 0; indexValue < value.length; indexValue++) {
            if(!contains(value[indexValue])){
                return false;
            }
        }
        return true;
    }

    public void addAll(int[] value){
        for (int indexValue = 0; indexValue < value.length; indexValue++) {
            add(value[indexValue]);
        }

    }

    public void removeAll(int[] value){
       for(int indexValue = 0; indexValue < value.length; indexValue++){
           remove(value[indexValue]);
       }
    }

    public void clear() {
        for (int index = 0; index < numberOfSets; index++) {
            set[index] = 0;
        }
        numberOfSets = 0;
    }

    public boolean equals(int[] value){
        for (int index = 0; index < numberOfSets; index++) {
            if (set[index] == value[index]) {
                return true;
            }
        }
        return false;
    }

    public int hashCode(){
        int code = 0;
        for (int index = 0; index < numberOfSets; index++) {
            code += set[index];
        }
        return code;
    }

    public int[] of(){

        return new int[] {};
    }

    public int[] ofTwoNumbers(int firstValue, int secondValue){
        int [] emptySet = new int [2];

        emptySet[0] = firstValue;
        emptySet[1] = secondValue;

        return emptySet;
    }

    public int[] ofThreeNumbers(int firstValue, int secondValue,int thirdValue){
        int [] emptySet = new int [3];

        emptySet[0] = firstValue;
        emptySet[1] = secondValue;
        emptySet[2] = thirdValue;

        return emptySet;
    }

    public int[] ofFourNumbers(int firstValue, int secondValue,int thirdValue,int fourthValue){
        int [] emptySet = new int [4];

        emptySet[0] = firstValue;
        emptySet[1] = secondValue;
        emptySet[2] = thirdValue;
        emptySet[3] = fourthValue;

        return emptySet;
    }

    public int[] ofFiveNumbers(int firstValue, int secondValue,int thirdValue,int fourthValue,int fifthValue){
        int [] emptySet = new int [5];

        emptySet[0] = firstValue;
        emptySet[1] = secondValue;
        emptySet[2] = thirdValue;
        emptySet[3] = fourthValue;
        emptySet[4] = fifthValue;

        return emptySet;
    }

    public int[] copyOf(){
        int[]  clone = new int[size];
        for (int index = 0; index < size; index++) {
            clone[index] = set[index];
        }
        return clone;
    }


    public boolean IsEmpty(){
        return numberOfSets == 0;
    }

    public int getSize() {
        return size;
    }

    public int getNumberOfSets() {
        return numberOfSets;
    }
}