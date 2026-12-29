
public class Report {

    static int calculateTotal(Student s) {
        return s.java + s.python + s.c;
    }

    static double calculatePercentage(Student s) {
        return calculateTotal(s) / 3.0;
    }
}
