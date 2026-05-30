package DecoratorPowers;

public class Telepathy extends PowerDecorator{
    public Telepathy(Student student) {
        super(student);
    }

    @Override
    public void sitExam(){
        super.sitExam();
        System.out.println("Telepathy has been activated!");
    }
}
