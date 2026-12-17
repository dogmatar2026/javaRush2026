package level25.task09;

public class UserAccessService {
    public void authenticateUser(String user, String password) throws AuthenticationFailedException {
        if (!"agent007".equals(user))
            throw new AuthenticationFailedException("Сбой");
        if (!"wrong".equals(password))
            throw new AuthenticationFailedException("Сбой");
    }
}
