package javabnb;

public class Tenants extends Users {
    private String email;

    public Tenants() {
        super();
    }

    public Tenants(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void setIDnumber(String IDnumber) {
        super.setIDnumber(IDnumber);
    }

    @Override
    public String getIDnumber() {
        return super.getIDnumber();
    }

    @Override
    public void setName(String name) {
        super.setName(name);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public String getAFM() {
        return super.getAFM();
    }

    @Override
    public void setAFM() {
        super.setAFM();
    }

    @Override
    public void setWhatUser(String whatUser) {
        super.setWhatUser(whatUser);
    }

    @Override
    public String getWhatUser() {
        return super.getWhatUser();
    }

    @Override
    public void dataForNewUser() {
        super.dataForNewUser();
    }
}