package credentialgenarator;

public class Employee {
    private final String firstName;
    private final String lastName;
    private String email;
    private String password;

    // Parameterized constructor as required
    public Employee(String firstName, String lastName) {
        this.firstName = firstName != null ? firstName.trim() : "";
        this.lastName  = lastName  != null ? lastName.trim()  : "";
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }

    public String getEmail()     { return email;     }
    public String getPassword()  { return password;  }

    public void setEmail(String email)       { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}
