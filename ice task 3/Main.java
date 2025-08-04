import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        int numberOfStaff;
        String location;

        System.out.print("Please enter your location:");
        location= sc.next();
        System.out.print("Please enter your staff number: " );
        numberOfStaff= sc.nextInt();


        StaffHiring st=new StaffHiring(numberOfStaff,location);
        st.printStaffHiring();




        }
    }