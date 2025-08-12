package loose.coupling;

public class LooseCouplingExample {
    public static void main(String[] args) {
        UserDataProvider userDataProvider = new UserDatabaseProvider();
        UserManager userManager = new UserManager(userDataProvider);
        System.out.println(userManager.getUserDetails());


        UserDataProvider webServiceDataProvider = new WebServiceDataProvider();
        UserManager webServiceManager = new UserManager(webServiceDataProvider);
        System.out.println(webServiceManager.getUserDetails());

        UserDataProvider newDbProvider = new NewUserDatabase();
        UserManager newDbManager = new UserManager(newDbProvider);
        System.out.println(newDbManager.getUserDetails());

    }
}
