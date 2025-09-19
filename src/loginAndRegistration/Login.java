package loginAndRegistration;

public class Login {
    private String firstName;
    private String lastName;
    private String userName;
    private String password;
    private String cellPhone;

    // -------- Constructor --------
    public Login(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // -------- Username checks --------
    public String checkUserName(String userName) {
        if (isUserNameValid(userName)) {
            this.userName = userName;
            return "Welcome " + firstName + " " + lastName + " it is great to see you.";
        } else {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
    }

    public boolean isUserNameValid(String userName) {
        // Must contain underscore AND be 5 or fewer characters
        return userName.contains("_") && userName.length() <= 5;
    }

    // -------- Password checks --------
    public String checkPasswordComplexity(String password) {
        if (isPasswordValid(password)) {
            this.password = password;
            return "Password successfully captured.";
        } else {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
    }

    public boolean isPasswordValid(String password) {
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
        boolean longEnough = password.length() >= 8;

        return hasUpper && hasNumber && hasSpecial && longEnough;
    }

    // -------- Cellphone checks --------
    public String checkCellPhoneNumber(String cellPhone) {
        if (isCellPhoneValid(cellPhone)) {
            this.cellPhone = cellPhone;
            return "Cell number successfully captured.";
        } else {
            return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }
    }

    public boolean isCellPhoneValid(String cellPhone) {
        // Must start with +27 (South Africa code) and have 11 digits total after +
        return cellPhone.matches("\\+27[0-9]{9}");
    }

    // -------- Login check --------
    public boolean login(String userName, String password) {
        return this.userName != null && this.password != null &&
               this.userName.equals(userName) && this.password.equals(password);
    }
}
