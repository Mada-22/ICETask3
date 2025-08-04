public class StaffHiring extends Staff{
    public StaffHiring(int staffNumber, String staffLocation) {
        super(staffNumber, staffLocation);
    }

    public String getStaffHiringProcess() {

        if(staffNumber<20){
            return "yes";
        }
        else{
            return "no";
        }

        }


    public String printStaffHiring(){
    System.out.print("""
            
            STAFF HIRING REPORT
            *******************
            """);

    System.out.print("LOCATION: " + getStaffLocation()+"\n");
    System.out.print("STAFF NUMBER: "+ getStaffNumber()+"\n");
    System.out.print("HIRE STAFF: " + getStaffHiringProcess());


   return getStaffLocation()+getStaffNumber()+getStaffHiringProcess(); }

}
