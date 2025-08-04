public abstract class Staff implements iStaff{
public int staffNumber;
String staffLocation;

public Staff(int staffNumber,String staffLocation){
    this.staffNumber=staffNumber;
    this.staffLocation=staffLocation;
}

    @Override
    public int getStaffNumber() {
        return staffNumber;
    }

    @Override
    public String getStaffLocation() {
        return staffLocation;
    }

    }








