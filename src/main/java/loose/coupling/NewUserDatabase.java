package loose.coupling;

import tightly.coupling.UserDatabase;

public class NewUserDatabase implements UserDataProvider {
    @Override
    public String getUserDetails() {
        return "New DB initialized";
    }
}
