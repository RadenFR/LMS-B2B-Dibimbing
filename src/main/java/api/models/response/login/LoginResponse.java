package api.models.response.login;

import java.util.List;

public class LoginResponse {

    public Data data;

    public static class Data {
        public Login login;
    }

    public static class Login {
        public User user;
        public List<ErrorItem> errors;
    }

    public static class User {
        public String id;
        public String username;
        public String role;
        public String companyId;
    }

    public static class ErrorItem {
        public String field;
        public String message;
    }
}