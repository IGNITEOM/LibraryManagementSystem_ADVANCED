import com.library.util.ValidationUtils;

public class ValidationUtilsTest {

    public static void main(String[] args) {

        System.out.println(
                "=== VALIDATION TESTS ==="
        );

        boolean emailTest =
                ValidationUtils.isValidEmail(
                        "om@gmail.com"
                );

        boolean phoneTest =
                ValidationUtils.isValidPhone(
                        "9876543210"
                );

        boolean isbnTest =
                ValidationUtils.isValidISBN(
                        "9780134685991"
                );

        boolean yearTest =
                ValidationUtils.isValidYear(
                        2026
                );

        boolean quantityTest =
                ValidationUtils.isValidQuantity(
                        10
                );

        System.out.println(
                "Email Validation: "
                        + (emailTest
                        ? "PASSED"
                        : "FAILED")
        );

        System.out.println(
                "Phone Validation: "
                        + (phoneTest
                        ? "PASSED"
                        : "FAILED")
        );

        System.out.println(
                "ISBN Validation: "
                        + (isbnTest
                        ? "PASSED"
                        : "FAILED")
        );

        System.out.println(
                "Year Validation: "
                        + (yearTest
                        ? "PASSED"
                        : "FAILED")
        );

        System.out.println(
                "Quantity Validation: "
                        + (quantityTest
                        ? "PASSED"
                        : "FAILED")
        );

        System.out.println(
                "=== TESTS COMPLETED ==="
        );
    }
}