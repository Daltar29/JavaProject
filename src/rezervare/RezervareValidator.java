package rezervare.check;

import rezervare.model.Rezervare;
import user.User;
import user.UserManager;
import java.util.List;

public class RezervareValidator {

    public boolean esteTimpulValid(Rezervare r) {
        return r.getStartTime().isBefore(r.getEndTime());
    }

    public boolean esteUserIdValid(int userId, List<User> users, UserManager userManager) {
        return userManager.getUserById(userId, users) != null;
    }
}
