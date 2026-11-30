import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OpzzySetTest{

    private OpzzySet set;

    @BeforeEach
    public void setUp() {

        set = new OpzzySet(5);
    }

    @Test
    public void testThat_ASetIsCreated_Can_Contain_Five_Set_Only_Which_Is_The_Size(){
        assertEquals(5, set.getSize());
    }

    @Test
    public void testThatTheSetIsEmpty(){
        assertTrue(set.IsEmpty());
    }

    @Test
    public void testThatElementCanBeAddedTo_TheSet(){
        assertTrue(set.IsEmpty());
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        assertEquals(4, set.getNumberOfSets ());
    }

    @Test
    public void testThatSimilarElementCannotBeAddedTo_TheSet(){
        assertTrue(set.IsEmpty());
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(3);
        set.add(4);
        assertEquals(4, set.getNumberOfSets());
    }

    @Test
    public void testThatElementCannotBeAddedTo_AFullSet(){
        assertTrue(set.IsEmpty());
        set.add(1);
        set.add(8);
        set.add(2);
        set.add(3);
        set.add(4);
        try{
            set.add(5);
        }
        catch(IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatICanRemoveASpecificElement_FromTheSet(){
        assertTrue(set.IsEmpty());
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        assertEquals(4, set.getNumberOfSets ());
        set.remove(1);
        set.remove(2);
        assertEquals(2, set.getNumberOfSets());
    }

    @Test
    public void testThatIfIWantToRemoveASpecificElement_AndItNotFoundInTheSet_ItThrowAnError(){
        assertTrue(set.IsEmpty());
        set.add(18);
        set.add(25);
        set.add(31);
        set.add(49);
        assertEquals(4, set.getNumberOfSets ());
        try{
            set.remove(20);
        }
        catch(IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatTheSpecificValue_IsInTheSet(){
        assertTrue(set.IsEmpty());
        set.add(5);
        set.add(70);
        set.add(200);
        set.add(32);
        assertEquals(4, set.getNumberOfSets ());
        assertTrue(set.contains(70));
        assertTrue(set.contains(200));
        assertFalse(set.contains(30));
        assertFalse(set.contains(49));
    }

    @Test
    public void testThatANewCollectionOfNumberCanBeReturn_Containing_TheSet(){
        assertTrue(set.IsEmpty());
        set.add(13);
        set.add(21);
        set.add(12);
        set.add(9);
        set.add(10);
        assertArrayEquals(new int[] {13,21,12,9,10},set.toArray());
    }

    @Test
    public void testIfTheSetContains_SpecificCollectionsOfNUmber(){
        assertTrue(set.IsEmpty());
        set.add(43);
        set.add(81);
        set.add(112);
        set.add(90);
        set.add(15);
        assertTrue(set.containAll(new int[] {15,81,112,90,43}));
        assertFalse(set.containAll(new int[] {15,81,112,76,93}));
    }

    @Test
    public void testThatFullCollectionOfNumbers_CanBeAddedToTheSet_AtOnce(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {23,54,34,89,90});
        assertEquals(5, set.getNumberOfSets ());
    }

    @Test
    public void testThatFullCollectionOfNumbers_CannotBeAddedToAFullSet_AtOnce_ItThrowsAnError(){
        assertTrue(set.IsEmpty());
        try{
            set.addAll(new int[] {23,54,34,40,90,45});
        }
        catch(IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatDuplicates_CannotBeAddedToTheSet_AtOnce(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {23,34,34,90,90});
        assertEquals(3, set.getNumberOfSets ());
    }

    @Test
    public void testThatACollectionOfNumbers_CanRemovedFromTheSet(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {23,54,34,89,90});
        assertEquals(5, set.getNumberOfSets ());
        set.removeAll(new int[] {54,34,90});
        assertEquals(2, set.getNumberOfSets ());
    }

    @Test
    public void testThatElementThatIsNotFound_CannotBeRemovedFromTheSet_ItThrowsAnError(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {23,54,34,89,90});
        assertEquals(5, set.getNumberOfSets ());
        try {
            set.removeAll(new int[]{30, 14, 20});
            assertEquals(2, set.getNumberOfSets());
        }
        catch(IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatAllTheElementInTheSet_CanBeDeletedAtOnce_ByUsingTheClearFunction(){
        assertTrue(set.IsEmpty());
        set.add(34);
        set.add(19);
        set.add(400);
        set.add(38);
        set.add(42);
        assertEquals(5, set.getNumberOfSets());
        set.clear();
        assertEquals(0, set.getNumberOfSets());
    }

    @Test
    public void testThatTwoSetsCanBeCompared_UsingTheEqualFunction(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {123,37,34,89,99});
        int[] newSet = {37,123,34,89,99};
        assertTrue(set.equals(newSet));
    }

    @Test
    public void testThatTheHashCodeOfASetCanBeGotten(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {10,37,34,89,20});
        assertEquals(190,set.hashCode());
        set.clear();
        set.addAll(new int[] {10,37,20,89,20});
        assertEquals(156,set.hashCode());
    }

    @Test
    public void testThatAcopyOfASetCanBeGotten(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {10,37,34,89,20});
        assertEquals(5, set.getNumberOfSets());
        assertArrayEquals(new int[] {10,37,34,89,20}, set.copyOf());
    }

    @Test
    public void testThatThe_Of_Function_ReturnAnEmptySet(){
        assertTrue(set.IsEmpty());
        assertArrayEquals(new int[] {},set.of());
    }

    @Test
    public void testThatThe_OfTwoNumbers_Function_ReturnACollectionOfTwoNumbersThatWasTaken(){
        assertTrue(set.IsEmpty());
        assertArrayEquals(new int[] {23,45} ,set.ofTwoNumbers(23,45));
    }

    @Test
    public void testThatThe_OfThreeNumbers_Function_ReturnACollectionOfThreeNumbersThatWasTaken(){
        assertTrue(set.IsEmpty());
        assertArrayEquals(new int[] {23,45,96},set.ofThreeNumbers(23,45,96));
    }

    @Test
    public void testThatThe_OfFourNumbers_Function_ReturnACollectionOfFourNumbersThatWasTaken(){
        assertTrue(set.IsEmpty());
        assertArrayEquals(new int[] {23,45,67,79} ,set.ofFourNumbers(23,45,67,79));
    }

    @Test
    public void testThatThe_OfFiveNumbers_Function_ReturnACollectionOfFiveNumbersThatWasTaken(){
        assertTrue(set.IsEmpty());
        assertArrayEquals(new int[] {23,45,42,13,58} ,set.ofFiveNumbers(23,45,42,13,58));
    }

   @Test
   public void testThatACopyOfTheSetCanBeRetured(){
        assertTrue(set.IsEmpty());
        set.addAll(new int[] {30,45,50,19,20});
        assertArrayEquals(new int[] {30,45,50,19,20},set.copyOf());
   }
}
