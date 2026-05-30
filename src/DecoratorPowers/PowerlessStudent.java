package DecoratorPowers;

import FactoryTask.Task;
import FactoryTask.TaskFactory;
import StrategyArrival.ArrivalStrategy;

public class PowerlessStudent extends Student{
    private String type;
    private ArrivalStrategy arrival;

    public PowerlessStudent(String name, String type, ArrivalStrategy arrival) {
        this.name=name;
        this.type = type;
        this.arrival = arrival;
    }

    @Override
    public void sitExam() {
        arrival.arrive();
        Task task= TaskFactory.createTask(type);
        System.out.println(name+" ("+type+") is solving a/an "+task.getTaskName()+".");

    }
}
