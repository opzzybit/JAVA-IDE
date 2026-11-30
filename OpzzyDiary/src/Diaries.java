import java.util.ArrayList;

public class Diaries {

    private ArrayList<Diary> diaries;

    Diary diary = new Diary("Opzzy","2008");

    public Diaries(){
        this.diaries = new ArrayList<>();
    }

    public void add(String username, String password) {
        if(diary.getUsername().equalsIgnoreCase(username)){
            throw new IllegalArgumentException("Username already exists!");
        }
        diaries.add(new Diary(username, password));
    }


    public Diary findByUsername(String username){
        for (Diary diary : diaries) {
            if(diary.getUsername().equalsIgnoreCase(username)){
                return diary;
            }
        }
        throw new IllegalArgumentException("Diary not found!");
    }

    public void delete(String username,String password){
        findByUsername(username);
        for (Diary diary : diaries) {
            if(diary.getPassword().equals(password)){
                diaries.remove(diary);
            }
        }
        throw new IllegalArgumentException("Password not found!");
    }


}
