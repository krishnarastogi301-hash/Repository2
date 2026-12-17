package StudentManagementSystem;

public class Student {
    String name;
    int rollNumber;
    int age;
    String branch;
    double marks;
    Student(String naam,int roll,int umar, String brnch,double mark){
        this.name=naam;
        this.rollNumber=roll;
        this.age=umar;
        this.branch=brnch;
        this.marks=mark;
    }
    Student(String naam,int roll,double marks){
        this.name=naam;
        this.rollNumber=roll;
        this.marks=marks;
    }
    protected void displayInfo(){
        System.out.println(this.name);
        System.out.println(this.rollNumber);
        System.out.println(this.age);
        System.out.println(this.branch);
        System.out.println(this.marks);
    }
    protected boolean isPassed(){
        if(marks<40)
        return false;
        else 
            return true;
    }
    protected String getGrade(){
        String grade=null;
        if(marks>=90)
        grade="A";
        else if(marks>=80)
            grade="B";
        else if(marks>=70)
            grade="C";
        else if(marks>55)
            grade="D";
        else if(marks>=40)
            grade="E";
        else
            grade="F";
        return grade;
    }
}
