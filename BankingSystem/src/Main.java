import com.bankingsystem.ClientDetails;
import com.bankingsystem.Loans;
import com.bankingsystem.Savings;

public class Main {
    public static void main(String[] args) {//Creating an object for the ClientDetail class and name the object "client"
        boolean employed = false;
        ClientDetails clientInfo = new ClientDetails("John", "124 Main", "johndoe@gmail", 62232323844L, employed); // Calls the constructor after the new. fetches from the contructors.


        System.out.println("My client details go as follows:" + clientInfo.getName());
        System.out.println("My client address is " + clientInfo.getAddress());
        System.out.println("My client employment status is " + clientInfo.isEmployed());


        Savings save = new Savings ("Money",1577887864L, 5000.00, 10000000);

        System.out.println("My client ACC is " + save.getAccountNumber());
    }
}



