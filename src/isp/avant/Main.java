package isp.avant;

public class Main {
    public static void main() {
        Worker human = new HumanWorker();
        human.work();
        human.eat();

        Worker robot = new RobotWorker();
        robot.work();
    }
}
