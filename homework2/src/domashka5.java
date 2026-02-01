public class Main {
//Произведите корректную (правильную) по вашему мнению реализацию с применением принципа YAGNI:
    //Создание многофункционального класса
    public static void main(String[] args) {
        User user = new User("Абылайхан", "user@mail.com", "Almaty");

        System.out.println(user.getName());
        System.out.println(user.getEmail());
        System.out.println(user.getAddress());
    }
}

class User {

    private String name;
    private String email;
    private String address;

    public User(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }
}
