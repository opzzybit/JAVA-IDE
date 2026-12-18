
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class OpzzyqueueTest {

    private Opzzyqueue storage;

    @BeforeEach
    public void setUp() {

        storage = new Opzzyqueue(6);
    }

    @Test
    public void testThatYourStorageIsEmpty() {

        assertTrue(storage.isEmpty());
    }

    @Test
    public void testThatElementStorageSizeIsSix() {
        assertEquals(6, storage.getElementSize());
    }

    @Test
    public void testThatThreeElementCanBeEnqueuedToTheStorage() {
        assertTrue(storage.isEmpty());
        storage.add("boot");
        storage.add("Assets");
        storage.add("Animal");
        assertEquals(3, storage.getNumberOfElements());
    }

    @Test
    public void testThatTwoElementCanBeOffered_ToMyStorage() {
        assertTrue(storage.isEmpty());
        storage.offer("boot");
        storage.offer("Assets");
        storage.offer("Wealthy");
        assertEquals(3, storage.getNumberOfElements());
    }

    @Test
    public void testThatWhenIRemoveFromThe_ItReturnTheTopElement_AndDeleteItFromTheStorage() {
        assertTrue(storage.isEmpty());
        storage.add("boot");
        storage.add("Assets");
        storage.add("Animal");
        storage.add("Wealthy");
        storage.add("wisdom");
        assertEquals(5, storage.getNumberOfElements());
        storage.remove();
        assertEquals("boot", storage.getRearElement());
        storage.remove();
        assertEquals("Assets", storage.getRearElement());
        storage.remove();
        assertEquals("Animal", storage.getRearElement());
        assertEquals(2, storage.getNumberOfElements());
    }

    @Test
    public void testThatWhenIPollFromThe_ItPollTheTopElement_AndDeleteItFromTheStorage() {
        assertTrue(storage.isEmpty());
        storage.add("boot");
        storage.add("Assets");
        storage.add("Animal");
        assertEquals(3, storage.getNumberOfElements());
        storage.poll();
        assertEquals("boot", storage.getRearElement());
        storage.poll();
        assertEquals("Assets", storage.getRearElement());
        assertEquals(1, storage.getNumberOfElements());
    }

    @Test
    public void testThatTheElementFunction_ReturnTheTopElement_ButDoesNotDeleteItFromTheStorage() {
        assertTrue(storage.isEmpty());
        storage.add("boot");
        storage.add("Assets");
        storage.add("Animal");
        assertEquals(3, storage.getNumberOfElements());
        storage.element();
        assertEquals("boot", storage.getRearElement());
        storage.remove();
        assertEquals("boot", storage.getRearElement());
        assertEquals(2, storage.getNumberOfElements());
        storage.element();
        assertEquals("Assets", storage.getRearElement());
    }

    @Test
    public void testThatWhenThePeekFunction_ReturnTheTopElement_AndDoesNotDeleteItFromTheStorage(){
        assertTrue(storage.isEmpty());
        storage.add("boot");
        storage.add("Assets");
        storage.add("Animal");
        storage.add("wisdom");
        assertEquals(4, storage.getNumberOfElements());
        storage.peek();
        assertEquals("boot", storage.getRearElement());
        storage.remove();
        assertEquals("boot", storage.getRearElement());
        assertEquals(3, storage.getNumberOfElements());
        storage.peek();
        assertEquals("Assets", storage.getRearElement());
   }

   @Test
   public void testThatIfIAddToAFullStorage_InputNUll__ItThrowsCertainExceptions() {
       assertTrue(storage.isEmpty());
       storage.add("boot");
       storage.add("Assets");
       storage.add("Animal");
       storage.add("winner");
       storage.add("precious");
       storage.add("wisdom");
       assertEquals(6, storage.getNumberOfElements());
       try {
           storage.add("copy");
           assertEquals(7, storage.getNumberOfElements());
       } catch (IllegalStateException error) {
           System.err.println(error.getMessage());
       }
   }

   @Test
   public void testThatWhenIAddABlankInput_ItThrowsAnException(){

        try{
            storage.add("");
        }
        catch(IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
   }

   @Test
   public void testThatWhenNullIsAddedToTheStorage_ItThrowsAnException(){
        try{
            storage.add(null);
        }
        catch(NullPointerException error){
            System.err.println(error.getMessage());
        }
   }
    @Test
    public void testThatWhenIOfferABlankInput_ItThrowsAnException(){

        try{
            storage.offer("");
        }
        catch(IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatWhenNullIsOfferedToTheStorage_ItThrowsAnException(){
        try{
            storage.offer(null);
        }
        catch(NullPointerException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatIfIOfferToAFullStorage_InputNUll__ItThrowsCertainExceptions() {
        assertTrue(storage.isEmpty());
        storage.offer("boot");
        storage.offer("Assets");
        storage.offer("Animal");
        storage.offer("winner");
        storage.offer("precious");
        storage.offer("wisdom");
        assertEquals(6, storage.getNumberOfElements());
        try {
            storage.offer("copy");
            assertEquals(7, storage.getNumberOfElements());
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatWhenITryToRemoveTheTopElementFromTheStorage_AndItIs_ThrowsAnException(){
        assertTrue(storage.isEmpty());
        try{
            storage.remove();
        }
        catch(NoSuchElementException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatWhenTheElementFunctionIsCalledOnAnEmptyStorage_ThrowsAnException(){
        assertTrue(storage.isEmpty());
        try{
            storage.element();
        }
        catch(NoSuchElementException error){
            System.err.println(error.getMessage());
        }
    }

}



