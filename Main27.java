import java.util.ArrayList;
class Employee{
    private int id;
    private String name;

    Employee(int id,String name){
        this.id=id;
        this.name=name;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
}
class Project{
    private String projectName;
    private int duration;
    private String status;

    Project(String projectName,int duration,String status){
        this.projectName=projectName;
        this.duration=duration;
        this.status=status;
    }
    void display(){
        System.out.println("Project: "+projectName);
        System.out.println("Duration: "+duration+" Months");
        System.out.println("Status: "+status);
    }
}
class Team{
    ArrayList<Employee> members=new ArrayList<>();

    void addEmployee(Employee e){
        for(int i=0;i<members.size();i++){
            if(members.get(i).getId()==e.getId()){
                System.out.println("Already Allocated");
                return;
            }
        }
        members.add(e);
        System.out.println("Employee Allocated");
    }
    void display(){
        for(int i=0;i<members.size();i++){
            System.out.println(members.get(i).getName());
        }
    }
}
class ProjectManager extends Employee{
    Project project;
    Team team=new Team();

    ProjectManager(int id,String name,Project project){
        super(id,name);
        this.project=project;
    }
    void allocate(Employee e){
        team.addEmployee(e);
    }
    void displayReport(){
        System.out.println("\nProject Allocation Report");
        System.out.println("Manager: "+getName());
        project.display();
        System.out.println("Team Members:");
        team.display();
    }
}
public class Main27{
    public static void main(String[] args){
        Project p=new Project("Smart City",6,"Ongoing");
        ProjectManager pm=new ProjectManager(101,"Ravi",p);

        Employee e1=new Employee(102,"Bhavana");
        Employee e2=new Employee(103,"Priya");

        pm.allocate(e1);
        pm.allocate(e2);
        pm.allocate(e1);

        pm.displayReport();
    }
}