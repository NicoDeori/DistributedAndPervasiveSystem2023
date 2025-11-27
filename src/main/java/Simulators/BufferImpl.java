package Simulators;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BufferImpl implements Buffer{

    static int bufferLenght = 8;
    static double overlap = 0.5;
    private LinkedList<Measurement> buffer;
    public final Object bufferLock;

    public BufferImpl() {
        buffer = new LinkedList<>();
        bufferLock = new Object();
    }
    @Override
    public void addMeasurement(Measurement m) {
        synchronized (bufferLock){
            buffer.add(m);
            System.out.println("Measurement added: " + m);
            if(buffer.size() == 8)
                bufferLock.notify();
        }
    }

    @Override
    public List<Measurement> readAllAndClean() {
        ArrayList<Measurement> l;
        synchronized (bufferLock){
            System.out.println("Read and clean");
            l = new ArrayList<>(buffer);
            // Sliding window
            for (int i = 0; i < bufferLenght * overlap; i++) {
                buffer.removeFirst();
            }
        }
        return l;
    }
    }

