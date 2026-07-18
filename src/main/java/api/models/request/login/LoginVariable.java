package api.models.request.login;

public class LoginVariable {

    public String usernameOrEmail;
    public String password;
    public String companyId;

    public LoginVariable(String usernameOrEmail, String password, String companyId) {
        this.usernameOrEmail = usernameOrEmail;
        this.password = password;
        this.companyId = companyId;
    }
}
