import java.util.ArrayList;

class EmployeesCrud {
    public static void main(String[] args) {

        ArrayList<String> employeeName = new ArrayList<>();
        ArrayList<Integer> employeeId = new ArrayList<>();

        // CREATE EMPLOYEES
        employeeName.add("Tev");
        employeeId.add(123);
        employeeName.add("Kat");
        employeeId.add(456);
        employeeName.add("Scott");
        employeeId.add(789);

        // READ EMPLOYEES
        for (int i = 0; i < employeeName.size(); i++)
            System.out.println("Employee Name: " + employeeName.get(i) + " Employee Id: " + employeeId.get(i));

        //UPDATE

        String updateEmployee = "Kat";
        for (int i = 0; i < employeeName.size(); i++) {
            if (employeeName.get(i).equals(updateEmployee)) {
                employeeName.set(i, "Ray");
                System.out.println("Employee Name: " + updateEmployee + " Has been updated to " + employeeName.get(i));
            }
        }
        //DELETE EMPLOYEE

        String deleteEmployee = "Ray";
        for (int i = 0 ; i <employeeName.size(); i++){
            if (employeeName.get(i).equals(deleteEmployee)) {
                employeeName.remove(i);
                System.out.println("Employee Name: " + deleteEmployee + " has been deleted");
                System.out.println("Employees remaining: " + employeeName );
            }
        }

        }
    }