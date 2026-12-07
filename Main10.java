class Course{
    int courseId;
    String courseName;
    double courseFee;
}
class OnlineCourse extends Course{
    String platformName;
    int duration;

    void display(){
        System.out.println("Course ID: "+courseId);
        System.out.println("Course Name: "+courseName);
        System.out.println("Platform: "+platformName);
        System.out.println("Duration: "+duration+" months");
        System.out.println("Final Fee: "+(courseFee+500));
    }
}
class OfflineCourse extends Course{
    String classroomLocation;
    int batchTiming;

    void display(){
        System.out.println("Course ID: "+courseId);
        System.out.println("Course Name: "+courseName);
        System.out.println("Classroom: "+classroomLocation);
        System.out.println("Batch Timing: "+batchTiming);
        System.out.println("Final Fee: "+(courseFee+1000));
    }
}
public class Main10{
    public static void main(String[] args){
        OnlineCourse o1=new OnlineCourse();
        o1.courseId=101;
        o1.courseName="Java";
        o1.courseFee=5000;
        o1.platformName="Udemy";
        o1.duration=3;

        OfflineCourse f1=new OfflineCourse();
        f1.courseId=102;
        f1.courseName="Python";
        f1.courseFee=6000;
        f1.classroomLocation="Palamaner";
        f1.batchTiming=10;

        o1.display();
        f1.display();
    }
}