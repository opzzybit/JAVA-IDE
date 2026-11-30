import java.util.ArrayList;

public class Diary {
    private String username;
    private String password;
    private boolean isLocked;
    private int entryIdCounter = 0;
    private ArrayList<Entry> entries;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.entries = new ArrayList<>();
        this.isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String userPassword) {
        if(userPassword.equals(password)) {
            isLocked = false;
        }
        else {
            throw new IllegalArgumentException("invalid password");
        }
    }

    public void lockDiary() {

        isLocked = true;
    }
    public void createEntry(String title, String body){
        if (isLocked) {
            throw new IllegalArgumentException("Diary is looked");
        }
        entryIdCounter++;
        Entry newEntry = (new Entry(entryIdCounter, title, body));
        entries.add(newEntry);
    }

    public void  deleteEntry(int entryId) {
        if(isLocked) {
            throw new IllegalArgumentException("invalid, It's locked");
        }
        else {
            Entry foundEntry =  findEntryById(entryId);
            entries.remove(foundEntry);
        }
    }

    public Entry findEntryById(int entryId) {
        if(isLocked) {
            throw new IllegalArgumentException("invalid, It's locked");
        }
        else {
            for (Entry entry : entries) {
                if (entry.getId() == entryId) {
                    return entry;
                }

            }
            throw new IllegalArgumentException("entry not found");
        }
    }

    public void  updateEntry(int entryId, String title, String body) {
        if(isLocked) {
            throw new IllegalArgumentException("invalid, It's locked");
        }
        Entry entry = findEntryById(entryId);
        entry.setTitle(title);
        entry.setBody(body);
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getNumberOfEntries() {
        return entries.size();
    }


}