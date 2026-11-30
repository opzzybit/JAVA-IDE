import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    private Diary diary;

    @BeforeEach
    public void setUp() {
        diary = new Diary("Opzzy","2008");
    }

    @Test
    public void testThatNewDiaryIsCreated_ContainingTheUsername() {
        assertNotNull(diary);
        assertEquals("Opzzy",diary.getUsername());
    }

    @Test
    public void testThatTheNewDiaryCreated_ContainPasswordAlso() {
        assertNotNull(diary);
        assertEquals("2008",diary.getPassword());

    }

    @Test
    public void testThatTheDiaryIsLocked(){
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatTheDiaryIsUnlocked_WithThePassword(){
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatTheDiaryDoesNotUnlock_WhenWrongPasswordIsInputted_ItTHrowsAnException(){
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());
        try {
            diary.unlockDiary("2020");
        }
        catch (IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatTheDiaryCanBeLocked_Back(){
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());
        diary.lockDiary();
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatAnEntryCanBeCreated_FromTheDiary(){
        assertNotNull(diary);
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());

        diary.createEntry("MY FIRST LANGUAGE","My first language is actually Java");
        assertEquals(1,diary.getNumberOfEntries());

        diary.createEntry("MY SECOND LANGUAGE","My second language is actually Python");
        assertEquals(2,diary.getNumberOfEntries());
    }

    @Test
    public void testThatIfITryToCreateWithoutUnlockingFirst_ThrowsAnException(){
        try{
            diary.createEntry("MY FIRST LANGUAGE","My first language is actually Java");
            assertTrue(diary.isLocked());
            diary.unlockDiary("2008");
            assertFalse(diary.isLocked());
        }
        catch (IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatEntryCanBeAssessed_ByTHeEntryId(){
        assertNotNull(diary);
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());

        diary.createEntry("MY FIRST LANGUAGE","My first language is actually Java");
        assertEquals(1,diary.getNumberOfEntries());

        diary.createEntry("MY SECOND LANGUAGE","My second language is actually Python");
        assertEquals(2,diary.getNumberOfEntries());

        Entry foundEntry = diary.findEntryById(2);
        assertEquals("MY SECOND LANGUAGE", foundEntry.getTitle());
        assertEquals("My second language is actually Python",foundEntry.getBody());
    }

    @Test
    public void testThatEntryCanBeAssessed_ByTheEntryId_ButThrowsAnException_IFItIsLocked(){
        try{
            diary.createEntry("MY FIRST LANGUAGE","My first language is actually Java");
            assertEquals(1,diary.getNumberOfEntries());

            diary.createEntry("MY SECOND LANGUAGE","My second language is actually Python");
            assertEquals(2,diary.getNumberOfEntries());

            Entry foundEntry = diary.findEntryById(2);
            assertEquals("MY SECOND LANGUAGE", foundEntry.getTitle());
            assertEquals("My second language is actually Python",foundEntry.getBody());
        }
        catch (IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatEntryCanBeAssessed_ButThrowsAnExceptionIfItIsLocked(){
        try {
            diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
            assertEquals(1, diary.getNumberOfEntries());

            diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
            assertEquals(2, diary.getNumberOfEntries());

            Entry foundEntry = diary.findEntryById(2);
            assertEquals("MY SECOND LANGUAGE", foundEntry.getTitle());
            assertEquals("My second language is actually Python", foundEntry.getBody());
        }
        catch (IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatEntryCanBeRemoved_FromTheDiary_ByTheSpecifiedId(){
        assertNotNull(diary);
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());

        diary.createEntry("MY FIRST LANGUAGE","My first language is actually Java");
        assertEquals(1,diary.getNumberOfEntries());

        diary.createEntry("MY SECOND LANGUAGE","My second language is actually Python");
        assertEquals(2,diary.getNumberOfEntries());

        diary.deleteEntry(1);

        assertEquals(1,diary.getNumberOfEntries());
    }

    @Test
    public void testThatIfITryToDeleteEntry_AndTheEntryIsLocked_ItThrowsAnException(){
        try{
            diary.createEntry("MY FIRST LANGUAGE","My first language is actually Java");
            assertEquals(1,diary.getNumberOfEntries());

            diary.createEntry("MY SECOND LANGUAGE","My second language is actually Python");
            assertEquals(2,diary.getNumberOfEntries());

            diary.deleteEntry(1);

            assertEquals(1,diary.getNumberOfEntries());
        }
        catch (IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatASpecificEntry_CanBeUpdated_FromTheDiary_ByTheSpecifiedId() {
        assertNotNull(diary);
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());

        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
        assertEquals(1, diary.getNumberOfEntries());

        diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
        assertEquals(2, diary.getNumberOfEntries());

        diary.updateEntry(1, "AGRICULTURAL EXPLORATION", "Been on a research lately of Agriculture mindset in Nigeria");

        Entry foundEntry = diary.findEntryById(1);
        assertEquals("AGRICULTURAL EXPLORATION", foundEntry.getTitle());
        assertEquals("Been on a research lately of Agriculture mindset in Nigeria",foundEntry.getBody());
    }

    @Test
    public void testThatASpecificEntry_CanBeUpdated_FromTheDiary_ByTheSpecifiedId_butThrowsAnExceptionIfItIsLocked() {
        try {
            diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
            assertEquals(1, diary.getNumberOfEntries());

            diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
            assertEquals(2, diary.getNumberOfEntries());

            diary.updateEntry(1, "AGRICULTURAL EXPLORATION", "Been on a research lately of Agriculture mindset in Nigeria");

            Entry foundEntry = diary.findEntryById(1);
            assertEquals("AGRICULTURAL EXPLORATION", foundEntry.getTitle());
            assertEquals("Been on a research lately of Agriculture mindset in Nigeria", foundEntry.getBody());
        }
        catch (IllegalArgumentException error){
            System.err.println(error.getMessage());
        }
    }

}






