import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryExceptionsTest {

    private DuplicateUsernameException duplicateUsernameException;
    private DiaryNotFoundException diaryNotFoundException;
    private InvalidPasswordException invalidPasswordException;
    private DiaryLockedException diaryLockedException;
    private EntryNotFoundException entryNotFoundException;

    @BeforeEach
    public void setUp() {
        duplicateUsernameException = new DuplicateUsernameException("Username already exists!");
        diaryNotFoundException = new DiaryNotFoundException("Diary not found!");
        invalidPasswordException = new InvalidPasswordException("Invalid password");
        diaryLockedException = new DiaryLockedException("Diary is locked");
        entryNotFoundException = new EntryNotFoundException("Entry not found");
    }

    @Test
    public void testThatDuplicateUsernameExceptionExists() {
        assertNotNull(duplicateUsernameException);
    }

    @Test
    public void testThatDiaryNotFoundExceptionExists() {
        assertNotNull(diaryNotFoundException);
    }

    @Test
    public void testThatInvalidPasswordExceptionExists() {
        assertNotNull(invalidPasswordException);
    }

    @Test
    public void testThatDiaryLockedExceptionExists() {
        assertNotNull(diaryLockedException);
    }

    @Test
    public void testThatEntryNotFoundExceptionExists() {
        assertNotNull(entryNotFoundException);
    }

    @Test
    public void testThatDuplicateUsernameExceptionStoresMessageAndCanBeThrown() {
        assertTrue(duplicateUsernameException instanceof RuntimeException);
        DuplicateUsernameException thrown = assertThrows(DuplicateUsernameException.class, () -> {
            throw duplicateUsernameException;
        });
        assertEquals("Username already exists!", thrown.getMessage());
    }

    @Test
    public void testThatDiaryNotFoundExceptionStoresMessageAndCanBeThrown() {
        assertTrue(diaryNotFoundException instanceof RuntimeException);
        DiaryNotFoundException thrown = assertThrows(DiaryNotFoundException.class, () -> {
            throw diaryNotFoundException;
        });
        assertEquals("Diary not found!", thrown.getMessage());
    }

    @Test
    public void testThatInvalidPasswordExceptionStoresMessageAndCanBeThrown() {
        assertTrue(invalidPasswordException instanceof RuntimeException);
        InvalidPasswordException thrown = assertThrows(InvalidPasswordException.class, () -> {
            throw invalidPasswordException;
        });
        assertEquals("Invalid password", thrown.getMessage());
    }

    @Test
    public void testThatDiaryLockedExceptionStoresMessageAndCanBeThrown() {
        assertTrue(diaryLockedException instanceof RuntimeException);
        DiaryLockedException thrown = assertThrows(DiaryLockedException.class, () -> {
            throw diaryLockedException;
        });
        assertEquals("Diary is locked", thrown.getMessage());
    }

    @Test
    public void testThatEntryNotFoundExceptionStoresMessageAndCanBeThrown() {
        assertTrue(entryNotFoundException instanceof RuntimeException);
        EntryNotFoundException thrown = assertThrows(EntryNotFoundException.class, () -> {
            throw entryNotFoundException;
        });
        assertEquals("Entry not found", thrown.getMessage());
    }
}
