import java.util.ArrayList;

public class Diaries {

    private ArrayList<Diary> diaries;

    public Diaries() {
        this.diaries = new ArrayList<>();
    }

    public void add(String username, String password) {
        for (Diary existingDiary : diaries) {
            if (existingDiary.getUsername().equalsIgnoreCase(username)) {
                throw new DuplicateUsernameException("Username already exists!");
            }
        }
        diaries.add(new Diary(username, password));
    }

    public Diary findByUsername(String username) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equalsIgnoreCase(username)) {
                return diary;
            }
        }
        throw new DiaryNotFoundException("Diary not found!");
    }

    public void delete(String username, String password) {
        Diary foundDiary = findByUsername(username);
        if (!foundDiary.getPassword().equals(password)) {
            throw new InvalidPasswordException("Invalid password!");
        }
        diaries.remove(foundDiary);
    }
}
