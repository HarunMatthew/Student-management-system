public class DemoMain {
    public static void main(String[] args) {
        System.out.println("Demo Student Management (no DB)");
        String[] cols = {"student_id","first_name","last_name","major","phone","gpa","date_of_birth"};
        String[][] rows = {
                {"1","John","Doe","CS","555-1234","3.5","2000-01-01"},
                {"2","Jane","Smith","Math","555-5678","3.8","1999-05-10"}
        };

        // print header
        for (String c : cols) {
            System.out.print(c + "\t");
        }
        System.out.println();

        // print rows
        for (String[] r : rows) {
            for (String v : r) {
                System.out.print(v + "\t");
            }
            System.out.println();
        }
    }
}
