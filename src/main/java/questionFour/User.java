package questionFour;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private List<Address> addresses;

    public User(String name, String email, List<Address> addresses) {
        this.name = name;
        this.email = email;
        this.addresses = new ArrayList<Address>();
    }

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public void addAddress(Address address) {
        this.addresses.add(address);
    }
}
