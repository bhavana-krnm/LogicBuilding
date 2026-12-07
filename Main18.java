abstract class Attendance{
    abstract void calculateWorkingHours();

    void displayAttendance(){
        System.out.println("Employee Attendance Report");
    }
}
class OfficeAttendance extends Attendance{
    int loginTime=9,logoutTime=17;
    @Override
    void calculateWorkingHours(){
        System.out.println("Office Working Hours: "+(logoutTime-loginTime)+" hours");
    }
}
class RemoteAttendance extends Attendance{
    int startTime=10,endTime=16;
    @Override
    void calculateWorkingHours(){
        System.out.println("Remote Working Hours: "+(endTime-startTime)+" hours");
    }
}
public class Main18{
    public static void main(String[] args){
        Attendance a=new OfficeAttendance();
        a.displayAttendance();
        a.calculateWorkingHours();

        a=new RemoteAttendance();
        a.displayAttendance();
        a.calculateWorkingHours();
    }
}