import java.util.ArrayList;
import java.util.List;
public class Admin extends User{
    private List<User> users;

    public Admin(String name) {
        super(name, "Yonetici");
        this.users = new ArrayList<>();
    }

    public void userAdd(User user){
        users.add(user);
        System.out.println("Sisteme Eklendi: " + user.getName());
    }

    public void multipleUserAdd(User[] users1){
        for(User user : users1){
            userAdd(user);
        }
    }

    public void userRemove(User user){
        users.remove(user);
        System.out.println("Sistemden Cikarildi: " + user.getName());
    }
    public void userList(){
        for(User user: users){
            user.userInfo();
        }
    }
}
