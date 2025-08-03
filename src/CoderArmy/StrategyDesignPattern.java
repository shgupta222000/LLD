package CoderArmy;

interface WalkableRobot{
    void walk();
}
class NormalWalk implements WalkableRobot
{
    public void walk()
    {
        System.out.println("Walking Normal");
    }
}
class NoWalk implements WalkableRobot{
    public void walk()
    {
        System.out.println("Not Walking");
    }
}

interface TalkableRobot{
    void talk();
}

class NormalTalk implements TalkableRobot{
    public void talk()
    {
        System.out.println("TAlking Normal");
    }
}
class Notalk implements TalkableRobot{
    public void talk()
    {
        System.out.println("Not talking");
    }
}
interface FlyableRobot{
    void fly();
}

class NormalFly implements FlyableRobot{
    @Override
    public void fly() {
        System.out.println("Flying Normal");
    }
}

class NoFly implements FlyableRobot
{
    @Override
    public void fly() {
        System.out.println("Not flying");
    }
}

abstract class Robot{
    protected WalkableRobot walkBehaviour;
    protected TalkableRobot talkBehaviour;
    protected FlyableRobot flyBehaviour;
    public Robot(WalkableRobot w, TalkableRobot t, FlyableRobot f)
    {
        this.walkBehaviour=w;
        this.talkBehaviour=t;
        this.flyBehaviour=f;
    }
    public void walk() {
        walkBehaviour.walk();
    }

    public void talk() {
        talkBehaviour.talk();
    }

    public void fly() {
        flyBehaviour.fly();
    }
    public abstract void projection();
}
class CompanionRobot extends Robot{

    public CompanionRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f)
    {
        super(w,t,f);
    }
    @Override
    public void projection() {
        System.out.println("Displaying Friendly companion behaviour");
    }
}

class WorkerRobot extends Robot{

    public WorkerRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f)
    {
        super(w,t,f);
    }
    @Override
    public void projection() {
        System.out.println("Displaying worker efiicency stats....");
    }
}
public class StrategyDesignPattern {
    public static void main(String[] args) {
        Robot robot1 =new CompanionRobot(new NormalWalk(), new NormalTalk(), new NoFly());
        robot1.walk();
        robot1.talk();
        robot1.fly();
        robot1.projection();

        System.out.println("-------------------------------------------");

        Robot robot2 = new WorkerRobot(new NoWalk(),new Notalk(),new NormalFly());
        robot2.walk();
        robot2.projection();
        robot2.talk();
        robot2.fly();
    }
}
