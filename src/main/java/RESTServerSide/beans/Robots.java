package RESTServerSide.beans;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Random;

import static java.lang.Math.abs;

@XmlRootElement
@XmlAccessorType (XmlAccessType.FIELD)
public class Robots {
    @XmlElement(name="cleaningrobots")
    private ArrayList<Robot> robotList;
    private ArrayList<Integer> districts = new ArrayList<Integer>();
    private HashMap<Robot, int[]> robotHashMap = new HashMap<>();

    private static Robots instance;

    // Getter
    public ArrayList<Robot> getRobotlist() {
        synchronized (robotList) {
            return robotList;
        }
    }

    public ArrayList<Integer> getDistricts() {
        return districts;
    }

    public HashMap<Robot, int[]> getRobotHashMap() {
        return robotHashMap;
    }

    // Setter
    public void setRobotlist(ArrayList<Robot> robotList) {
        this.robotList = robotList;
    }

    public void setDistricts(ArrayList<Integer> districts) {
        this.districts = districts;
    }

    public void setRobotHashMap(HashMap<Robot, int[]> robotHashMap) {
        this.robotHashMap = robotHashMap;
    }

    private Robots(){
        robotList = new ArrayList<>();
        for(int i = 0; i < 4; i++)
            districts.set(i, 0);
    }

    // Aggiunge un robot
    public synchronized RobotData add(Robot robot){
        synchronized (robotList) {
        for ( Robot r : this.getRobotlist() ) {
            if (robot.getId() == r.getId())
                return null;
        }
        int coordinates[] = calculateCoordinates();
            robotList.add(robot);
            robotHashMap.put(robot, coordinates);
            districts.set(getDistrict(coordinates[0], coordinates[1]), getDistrict(coordinates[0], coordinates[1]) + 1);
            return new RobotData(getRobotlist(), coordinates);
        }
    }

    // Calcola coordinate bilanciando il numero di robot in ogni distretto
    private int[] calculateCoordinates() {
        Integer min = districts.get(0);
        for (Integer i: districts) {
            if(min < districts.get(i))
                min = districts.get(i);
        }
        int x = 0, y = 0;
        boolean ok = false;
        while(!ok) {
            Random rd = new Random();
            x = abs(rd.nextInt() % 10);
            y = abs(rd.nextInt() % 10);
            int d = getDistrict(x, y);
            if(Objects.equals(districts.get(d), min))
                ok = true;
        }
        return new int[]{x, y};
    }

    // Ottieni il numero del distretto a partire dalle coordinate
    private int getDistrict(int x, int y){
        // D1
        if(0 <= x && x <=4 && 0 <= y && y <=4)
            return 0;
        // D2
        if(0 <= x && x <=4 && 5 <= y && y <=9)
            return 1;
        // D3
        if(5 <= x && x <= 9 && 5 <= y && y <=9)
            return 2;
        // D4
        if(5 <= x && x <=9 && 0 <= y && y <=4)
            return 3;
        return 0;
    }

    // Rimuove un robot
    public synchronized Robot removeRobot(int id){
        synchronized (robotList) {
            for (Robot r : this.robotList) {
                if (r.getId() == id) {
                    this.robotList.remove(r);
                    int[] coordinates = robotHashMap.get(r);
                    robotHashMap.remove(r);
                    districts.set(getDistrict(coordinates[0], coordinates[1]), getDistrict(coordinates[0], coordinates[1]) - 1);
                    return r;
                }
            }
            return null;
        }
    }

    // Ottiene robot dall'id
    public synchronized Robot getById(int id){
        for ( Robot r : this.getRobotlist() ) {
            if ( id == r.getId())
                return r;
        }
        return null;
    }

    // Singleton
    public synchronized static Robots getInstance(){
        if(instance==null)
            instance = new Robots();
        return instance;
    }

}
