package RESTServerSide.beans;

import java.util.ArrayList;

// Used to send data about pos and other robots
public class RobotData {
    private ArrayList<Robot> robotList;
    private int[] coordinates;

    public RobotData(ArrayList<Robot> cleaningRobotList, int[] coordinates) {
        this.robotList = cleaningRobotList;
        this.coordinates = coordinates;
    }

}
