package FactoryTask;

import DecoratorPowers.Student;

public class TaskFactory {
    public static  Task createTask(String studentType){
        if(studentType==null){
            throw new IllegalArgumentException("Student type cannot be null");
        }
        return switch (studentType){
            case "wonderkid" ->new HardPass();
            case "fitness maniac"->new EasyPeasy();
            case "kalitko" ->new SunnyFunny();
            default ->throw new IllegalArgumentException("Unknown student type: "+studentType);
        };
    }
}
