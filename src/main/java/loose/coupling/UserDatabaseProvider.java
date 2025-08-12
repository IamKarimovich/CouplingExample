package loose.coupling;

public class UserDatabaseProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        // db access logic here
        return "User details from db";
    }


}
