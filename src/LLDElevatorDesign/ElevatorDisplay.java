package LLDElevatorDesign;

public class ElevatorDisplay {
    int floor;
    Direction direction;
    public void setDisplay(int floor,Direction direction)
    {
        this.direction=direction;
        this.floor=floor;
    }
    public void ShowDisplay()
    {
        System.out.println(floor);
        System.out.println(direction);
    }

    public void showDisplay() {

    }
}
