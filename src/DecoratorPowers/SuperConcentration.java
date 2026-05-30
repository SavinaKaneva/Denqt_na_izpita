package DecoratorPowers;

public class SuperConcentration extends PowerDecorator{
    public SuperConcentration(Student student) {
        super(student);
    }

    @Override
    public void sitExam(){
        super.sitExam();
        System.out.println("Super Concentration has been activated!");
    }
}
