package loose.coupling;

public class WebServiceDataProvider implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "User Data Fetching from Web Service";
    }
}
