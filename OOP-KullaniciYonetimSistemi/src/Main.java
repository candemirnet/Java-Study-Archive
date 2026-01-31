public class Main {
    public static void main(String[] args) {
        Admin admin = new Admin("Can");

        User user1 = new User("Ayse" , "Normal Kullanici");
        User user2 = new User("Veli" , "Normal Kullanici");

        User[] users = {user1 , user2};

        admin.multipleUserAdd(users);
        //admin.userAdd(user1);
        //admin.userAdd(user2);
    }
}