package SingletonUni;

import DecoratorPowers.Student;

import java.util.List;

public class University {
    private static University instance;

    private University(){}

    public static University getInstance(){
        if(instance==null){
            instance=new University();
        }
        return instance;
    }

    public void sitExam(
            List<Student> students)
    {
        students.forEach(Student ->Student.sitExam());
    }
}
