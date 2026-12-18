public class UserManager {
    public void addUser(User user){
        if (user.getAge()<18) {
            throw new IllegalArgumentException("User is not Adult");
        }

        System.out.println("User Added");
    }

    public void delete(User user){
        System.out.println("User Deleted");
    }

    public void update(User user){
        if (user.getAge()<18) {
            throw new IllegalArgumentException("User is not Adult");
        }

        System.out.println("User Updated");
    }

    public void get(User user){
        System.out.println("User returned");
    }

    public void Logactivity(){
        System.out.println("User activity Logged");
    }
}
