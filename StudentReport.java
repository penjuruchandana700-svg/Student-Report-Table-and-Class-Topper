public class StudentReport {
    public static void main(String[] args) {

        String[] names = {"chandu", "sai", "ammu", "ram"};
        int[][] marks = {
            {88, 90, 78},
            {92, 72, 98},
            {89, 75, 80},
            {90, 79, 84}
        };

        int topperIndex = 0;
        int highestTotal = 0;

        System.out.println("------------------------------------------------");
        System.out.printf("%-10s %8s %8s %8s %8s%n",
                "Name", "Java", "Python", "C", "Total");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < names.length; i++) {

            int total = marks[i][0] + marks[i][1] + marks[i][2];

            System.out.printf("%-10s %8d %8d %8d %8d%n",
                    names[i], marks[i][0], marks[i][1],
                    marks[i][2], total);

            if (total > highestTotal) {
                highestTotal = total;
                topperIndex = i;
            }
        }

        System.out.println("------------------------------------------------");

        System.out.println("\nCLASS TOPPER");
        System.out.println("Name  : " + names[topperIndex]);
        System.out.println("Total : " + highestTotal);
        System.out.println("Percentage : " +
                (highestTotal / 3.0) + "%");
    }
}
give me files for this code
