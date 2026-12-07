class EmployeeAccount{
    int employeeId;
    String username;
    private String password;
    String accessLevel;

    EmployeeAccount(int employeeId,String username,String password,String accessLevel){
        this.employeeId=employeeId;
        this.username=username;
        this.password=password;
        this.accessLevel=accessLevel;
    }

    void updatePassword(String oldPassword,String newPassword){
        if(password.equals(oldPassword)){
            password=newPassword;
            System.out.println("Password Updated");
        }else{
            System.out.println("Wrong Password");
        }
    }

    void displayDetails(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Username: "+username);
        System.out.println("Access Level: "+accessLevel);
    }
}

public class Main6{
    public static void main(String[] args){
        EmployeeAccount e1=new EmployeeAccount(101,"Bhavana","1234","Admin");
        EmployeeAccount e2=new EmployeeAccount(102,"Komala","5678","User");

        e1.updatePassword("1234","4321");
        e1.displayDetails();

        e2.updatePassword("1111","2222");
        e2.displayDetails();
    }
}