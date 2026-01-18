package challanges.flexible.constructors;

import java.time.LocalDate;

public class Employee extends Person {
    public Employee(LocalDate dateOfBirth) {
        //add the verification here of the date of birth, so the person is not older then 130 days
        // throw IllegalArgumentException in this case
        super(dateOfBirth);
    }
}
