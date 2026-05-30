package DecoratorPowers;

public class FastWriting extends PowerDecorator{
    public FastWriting(Student student) {
        super(student);
    }

    @Override
    public void sitExam(){
        super.sitExam();
        System.out.println("Fast writing has been activated!");
    }
}
