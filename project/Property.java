public class Property {

    private int id;
    private String title;
    private String city;
    private int rent;
    private String owner;
    private String photo;  // stores photo file path

    // ----- Constructor -----
    public Property(String title, String city, int rent, String owner, String photo) {
        this.title = title;
        this.city = city;
        this.rent = rent;
        this.owner = owner;
        this.photo = photo;
    }

    // ----- GETTERS -----
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCity() {
        return city;
    }

    public int getRent() {
        return rent;
    }

    public String getOwner() {
        return owner;
    }

    public String getPhoto() {
        return photo;
    }

    // ----- SETTERS -----
    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setRent(int rent) {
        this.rent = rent;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}
