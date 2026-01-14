package model;

public class Client {
    private int clientId;
    private String name;
    private String email;
    private String phone;
    private String country;

    public Client(int clientId, String name, String email, String phone, String country) {
        this.clientId = clientId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.country = country;
    }

    public int getClientId() { return clientId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCountry() { return country; }
}
