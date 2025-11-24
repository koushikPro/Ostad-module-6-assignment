public class Student extends Person {
    private String major;
    private int creditsCompleted;

    public Student(String name, String email, String major, int creditsCompleted) {
        super(name, email);
        this.major = major;
        this.creditsCompleted = creditsCompleted;
    }

    public int getCreditsCompleted() {
        return creditsCompleted;
    }

    public void setCreditsCompleted(int creditsCompleted) {
        this.creditsCompleted = creditsCompleted;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public String toString() {
        return "Student Information:\n" +
                "ID: " + getID() + "\n" +
                "Name: " + getName() + "\n" +
                "Email: " + getEmail() + "\n" +
                "Major: " + major + "\n" +
                "Credits Completed: " + creditsCompleted;
    }


}
