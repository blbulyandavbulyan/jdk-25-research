package challanges.flexible.constructors;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EmployeeTest {

    @Test
    @Order(1)
    void shouldThrowExceptionWhenPersonIsTooOld() {
        LocalDate oldDate = LocalDate.now().minusDays(200);
        assertThatThrownBy(() -> new Employee(oldDate))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Order(2)
    void shouldThrowExceptionFastWhenPersonIsTooOld() {
        // Arrange: Create a date much older than 130 days
        LocalDate oldDate = LocalDate.now().minusDays(200);

        // Act & Assert
        // We wrap the call in a 500ms timeout.
        // If it hits the 10s sleep in Person, this will fail immediately.
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> {
            assertThatThrownBy(() -> new Employee(oldDate))
                    .isInstanceOf(IllegalArgumentException.class);
        }, "Validation took too long! It likely happened after the super constructor sleep.");
    }

    @Test
    @Order(3)
    void shouldNotThrowExceptionWhenPersonIsNotTooOld() {
        LocalDate date = LocalDate.now().minusDays(130);
        assertThatNoException().isThrownBy(() -> new Employee(date));
    }

    @Test
    @Order(4)
    void employeeClassShouldNotContainStaticMethods() {
        List<Method> methodLists = Arrays.asList(Employee.class.getDeclaredMethods());

        assertThat(methodLists).as("Employee class should not have any static methods")
                .noneMatch(method -> Modifier.isStatic(method.getModifiers()));
    }

    @Test
    @Order(5)
    void personClassShouldNotContainAnyStaticMethods() {
        List<Method> methodLists = Arrays.asList(Person.class.getDeclaredMethods());

        assertThat(methodLists).as("Person class should not have any static methods")
                .noneMatch(method -> Modifier.isStatic(method.getModifiers()));

    }
}