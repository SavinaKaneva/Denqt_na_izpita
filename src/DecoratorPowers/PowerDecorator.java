package DecoratorPowers;

public class PowerDecorator extends Student{
    protected Student powerfulStudent;

    public PowerDecorator(Student student) {
        this.powerfulStudent = student;
    }

    @Override
    public void sitExam() {
        powerfulStudent.sitExam();
    }
}
