package Simulators;

import CleaningRobot.CleaningRobot;

import java.util.ArrayList;
import java.util.List;

public class Sensor extends Thread{
    private CleaningRobot cleaningRobot;
    private BufferImpl sensorBuffer;
    private PM10Simulator simulator;
    private ArrayList<Measurement> robotBuffer;
    private final Object lock;

    public Sensor(CleaningRobot cleaningRobot) {
        this.cleaningRobot = cleaningRobot;
        sensorBuffer = new BufferImpl();
        simulator = new PM10Simulator(sensorBuffer);
        robotBuffer = new ArrayList<>();
        lock = new Object();
    }

    public void run() {
        simulator.start();
        try {
            while(true){
                synchronized (sensorBuffer.bufferLock) {
                    sensorBuffer.bufferLock.wait();
                }
                addMeasurement(getAvg(sensorBuffer.readAllAndClean()));
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private Measurement getAvg(List<Measurement> list){
        double avgValue = 0;
        String type = "";
        long timestamp = 0;
        for (Measurement m : list) {
            avgValue += m.getValue();
            type = m.getType();
            timestamp += m.getTimestamp();
        }
        return new Measurement("" + cleaningRobot.getId(), type, avgValue, timestamp);
    }

    private void addMeasurement(Measurement m) {
        synchronized (lock) {
            robotBuffer.add(m);
        }
    }

    public ArrayList<Measurement> getAverageList() {
        ArrayList<Measurement> ret;
        synchronized (lock) {
            ret = new ArrayList<>(robotBuffer);
            robotBuffer = new ArrayList<>();
        }
        return ret;
    }

    @Override
    public String toString() {
        String ret = "Robot buffer";
        for (Measurement m : robotBuffer) {
            ret += m + "\n";
        }
        return ret;
    }
}
