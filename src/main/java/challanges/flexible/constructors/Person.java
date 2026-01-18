package challanges.flexible.constructors;

import java.time.LocalDate;

public class Person {
    protected LocalDate dateOfBirth;

    public Person(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
        try {
            //imitation of heavy operations in the parent constructor
            Thread.sleep(10_000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
