package CleaningRobot;

import NetworkGrpc.PresentationClient;
import NetworkGrpc.QuitClient;
import NetworkGrpc.ServerRobot;
import Simulators.Sensor;

import java.util.ArrayList;
import java.util.Random;


public class CleaningRobot {
    private int id;
    private int port;
    private String ip;
    protected int[] coordinates;
    private Object robotListLock;
    private ArrayList<CleaningRobot> robotList;
    private Rest rest;
    // Sensor per rilevare
    private Sensor sensor;
    private int district;
    // MQTT
    private MQTTPub pub;
    // Modulo per eliminare il robot
    private QuitModule quitModule;
    // Token meccanico
    private boolean token = false;
    private boolean needFix = false;

    // Modulo per il server grpc
    private ServerRobot serverRobot;
    public CleaningRobot(int id, String ip, int port) {
        this.id = id;
        this.port = port;
        this.ip = ip;
        rest = new Rest(this);
    }
    public CleaningRobot(){}

    public int calculateDistrict(){
        if(0 <= getX() && getX() <=4 && 0 <= getY() && getY() <=4)
            return  1;
        // D2
        else if(0 <= getX() && getX() <=4 && 5 <= getY() && getY() <=9)
            return  2;
        // D3
        else if(5 <= getX() && getX() <= 9 && 5 <= getY() && getY() <=9)
            return  3;
        // D4
        else
            return  4;
    }

    public void run(){
        // Set up Rest
        if (!rest.initialize()){
            System.out.println("Error");
            return;
        }

        // Modulo per quittare
        quitModule = new QuitModule(this);
        quitModule.start();

        // Calcola il distretto
        district = calculateDistrict();

        // Start sensor
        sensor = new Sensor(this);
        sensor.start();

        // Start MQTT
        pub = new MQTTPub(district, sensor);
        pub.start();

        // Start server
        serverRobot = new ServerRobot(this);
        serverRobot.start();

        // Gestione token e ingresso network
        presentation();
    }

    public void presentation(){
        synchronized (robotListLock) {
            if (robotList.isEmpty())
                token = true;
            else {
                for (CleaningRobot r : robotList) {
                    PresentationClient clientR = new PresentationClient(this, r);
                    clientR.start();
                }
            }
        }
    }

    public void quitNetwork(){
        for (CleaningRobot r : robotList) {
            QuitClient clientQ = new QuitClient(this, r);
            clientQ.start();
        }
    }

    protected void stop(){
        quitNetwork();
        pub.stopPub();
        System.exit(0);
        rest.quit();
    }

    public static void main(String[] args) {


        Random rd = new Random();
        CleaningRobot r = new CleaningRobot(rd.nextInt(1000), "localhost", 1000 + rd.nextInt(3000));
        /*
        Scanner sc = new Scanner(System.in);
        System.out.println("Insert robot ID and port");
        CleaningRobot r = new CleaningRobot(sc.nextInt(), "localhost", sc.nextInt()); */
        r.run();
    }

    // Getter
    public int getId() {
        return id;
    }

    public boolean isNeedFix() {
        return needFix;
    }

    public int getDistrict() {
        return district;
    }

    public int getPort() {
        return port;
    }

    public String getIp() {
        return ip;
    }

    public ArrayList<CleaningRobot> getRobotList() {
        synchronized (robotListLock) {
            return robotList;
        }
    }

    public Object getRobotListLock() {
        return robotListLock;
    }

    public int[] getCoordinates() {
        return coordinates;
    }

    // Coordinates
    public int getX() {
        return coordinates[0];
    }

    public int getY() {
        return coordinates[1];
    }

    // Setter

    public void setId(int id) {
        this.id = id;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void setCoordinates(int[] coordinates) {
        this.coordinates = coordinates;
    }

    public void setRobotList(ArrayList<CleaningRobot> robotList) {
        this.robotList = robotList;
    }
}
