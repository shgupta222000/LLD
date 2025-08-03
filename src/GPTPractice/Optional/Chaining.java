package GPTPractice.Optional;
//🔸 Example 4: Chaining Optional Calls

//import sun.jvm.hotspot.debugger.Address;

import java.util.Optional;

class User{
    Optional<String>email;
    Optional<Address> address;

    public Optional<String> getEmail() {
        return email;
    }

    public Optional<Address> getAddress() {
        return address;
    }
}

class Address{
    Optional<String>city;

    public Optional<String> getCity() {
        return city;
    }
}
public class Chaining {

    public static void main(String[] args) {
        Optional<User> user = Optional.of(new User());
        String city = user.flatMap(User::getAddress)
                .flatMap(Address::getCity)
                .orElse("City Not Found");

        System.out.println(city);
    }
}
