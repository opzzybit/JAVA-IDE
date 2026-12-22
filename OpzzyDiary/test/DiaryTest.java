import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    private Diary diary;

    @BeforeEach
    public void setUp() {
        diary = new Diary("Opzzy", "2008");
    }

    @Test
    public void testThatNewDiaryIsCreated_ContainingTheUsername() {
        assertNotNull(diary);
        assertEquals("Opzzy", diary.getUsername());
    }

    @Test
    public void testThatTheNewDiaryCreated_ContainPasswordAlso() {
        assertNotNull(diary);
        assertEquals("2008", diary.getPassword());
    }

    @Test
    public void testThatTheDiaryIsLocked() {
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatTheDiaryIsUnlocked_WithThePassword() {
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatTheDiaryDoesNotUnlock_WhenWrongPasswordIsInputted_ItTHrowsAnException() {
        assertTrue(diary.isLocked());
        assertThrows(InvalidPasswordException.class, () -> diary.unlockDiary("2020"));
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatTheDiaryCanBeLocked_Back() {
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());
        diary.lockDiary();
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatAnEntryCanBeCreated_FromTheDiary() {
        assertNotNull(diary);
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());

        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
        assertEquals(1, diary.getNumberOfEntries());

        diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
        assertEquals(2, diary.getNumberOfEntries());
    }

    @Test
    public void testThatIfITryToCreateWithoutUnlockingFirst_ThrowsAnException() {
        assertTrue(diary.isLocked());
        assertThrows(DiaryLockedException.class, () ->
                diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java"));
    }

    @Test
    public void testThatEntryCanBeAssessed_ByTHeEntryId() {
        assertNotNull(diary);
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());

        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
        assertEquals(1, diary.getNumberOfEntries());

        diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
        assertEquals(2, diary.getNumberOfEntries());

        Entry foundEntry = diary.findEntryById(2);
        assertEquals("MY SECOND LANGUAGE", foundEntry.getTitle());
        assertEquals("My second language is actually Python", foundEntry.getBody());
    }

    @Test
    public void testThatEntryCanBeAssessed_ByTheEntryId_ButThrowsAnException_IFItIsLocked() {
        diary.unlockDiary("2008");
        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
        diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
        diary.lockDiary();

        assertTrue(diary.isLocked());
        assertThrows(DiaryLockedException.class, () -> diary.findEntryById(2));
    }

    @Test
    public void testThatIfEntryIdDoesNotExist_ItThrowsEntryNotFoundException() {
        diary.unlockDiary("2008");
        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");

        assertThrows(EntryNotFoundException.class, () -> diary.findEntryById(99));
    }

    @Test
    public void testThatEntryCanBeRemoved_FromTheDiary_ByTheSpecifiedId() {
        assertNotNull(diary);
        assertTrue(diary.isLocked());
        diary.unlockDiary("2008");
        assertFalse(diary.isLocked());

        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
        assertEquals(1, diary.getNumberOfEntries());

        diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
        assertEquals(2, diary.getNumberOfEntries());

        diary.deleteEntry(1);

        assertEquals(1, diary.getNumberOfEntries());
    }

    @Test
    public void testThatIfITryToDeleteEntry_AndTheEntryIsLocked_ItThrowsAnException() {
        diary.unlockDiary("2008");
        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
        diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
        diary.lockDiary();

        assertTrue(diary.isLocked());
        assertThrows(DiaryLockedException.class, () -> diary.deleteEntry(1));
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
        assertEquals("Been on a research lately of Agriculture mindset in Nigeria", foundEntry.getBody());
    }

    @Test
    public void testThatASpecificEntry_CanBeUpdated_FromTheDiary_ByTheSpecifiedId_butThrowsAnExceptionIfItIsLocked() {
        diary.unlockDiary("2008");
        diary.createEntry("MY FIRST LANGUAGE", "My first language is actually Java");
        diary.createEntry("MY SECOND LANGUAGE", "My second language is actually Python");
        diary.lockDiary();

        assertTrue(diary.isLocked());
        assertThrows(DiaryLockedException.class, () ->
                diary.updateEntry(1, "AGRICULTURAL EXPLORATION", "Been on a research lately of Agriculture mindset in Nigeria"));
    }
}
