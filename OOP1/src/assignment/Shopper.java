package assignment;

class Shopper {
    private String fullName;
    private String email;

    public Shopper(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public String toString() {
        return fullName + " (" + email + ")";
    }
}