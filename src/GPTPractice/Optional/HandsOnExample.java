package GPTPractice.Optional;


import javax.swing.text.html.Option;
import java.sql.SQLOutput;
import java.util.Optional;

public class HandsOnExample {
    //🔸 Example 1: Create Optional and Check Value
    public static void main(String[] args) {
        Optional<String>name =Optional.of("Shubham");
        System.out.println(name.isPresent());
        System.out.println(name.get());

        //🔸 Example 2: Avoid NullPointerException
        Optional<String> nickname =Optional.ofNullable(null);
        String result = nickname.orElse("Annonymous");
        System.out.println(result);

        //🔸 Example 3: Transform Using map()

        Optional<String> user =Optional.of("riya");
        String upper = user.map(String::toUpperCase)
                .orElse("Unknown");

        System.out.println(upper);

        //🔸 Example 4: Chaining Optional Calls


    }


}
