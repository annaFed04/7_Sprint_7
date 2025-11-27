package Info;

public class CourierInfo {
    private String login;
    private String password;
    private String firstName;
    private Integer id;

    public String fetchLogin() {
        return login;
    }

    public CourierInfo assignLogin(String login) {
        this.login = login;
        return this;
    }

    public String retrievePassword() {
        return password;
    }

    public CourierInfo updatePassword(String password) {
        this.password = password;
        return this;
    }

    public String pullFirstName() {
        return firstName;
    }

    public void defineFirstName(String firstName) {
        this.firstName = firstName;
    }

    public Integer extractId() {
        return id;
    }

    public CourierInfo specifyId(Integer id) {
        this.id = id;
        return this;
    }
}