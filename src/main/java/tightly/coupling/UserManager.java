package tightly.coupling;

public class UserManager {

    private  UserDatabase userDb = new UserDatabase();

    public String getUserDetails() {
        return userDb.getUserDetails();
    }

}
