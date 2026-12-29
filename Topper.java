
public class Topper {

    static int findTopper(Student[] students) {
        int topperIndex = 0;

        for (int i = 1; i < students.length; i++) {
            if (Report.calculateTotal(students[i]) >
                Report.calculateTotal(students[topperIndex])) {
                topperIndex = i;
            }
        }

        return topperIndex;
    }
}
