package CleaningRobot;

import Simulators.Measurement;
import Simulators.Sensor;
import com.google.gson.Gson;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import java.util.ArrayList;

public class MQTTPub extends Thread{

    // MQTT Stuff
    private MqttClient client;
    private static String broker = "tcp://localhost:1883";
    private final String clientId;
    private static String topic;
    int qos = 2;
    // Condizione per terminare
    boolean stop = false;
    // Sensor per inviare info
    Sensor sensor;
    public MQTTPub(int district, Sensor sensor){
        this.clientId = MqttClient.generateClientId();
        topic = "greenfield/pollution/district" + district;
        this.sensor = sensor;
    }

    // Starta il pub al distretto corrispondente
    public void startPub(){
        try {
        client = new MqttClient(broker, clientId);
        MqttConnectOptions connOpts = new MqttConnectOptions();
        connOpts.setCleanSession(true);

        // Connect the client
        System.out.println(clientId + " Connecting Broker " + broker);
        client.connect(connOpts);
        System.out.println(clientId + " Connected : " + Thread.currentThread().getId());

        }catch (MqttException me ) {
            System.out.println("reason " + me.getReasonCode());
            System.out.println("msg " + me.getMessage());
            System.out.println("loc " + me.getLocalizedMessage());
            System.out.println("cause " + me.getCause());
            System.out.println("excep " + me);
            me.printStackTrace();
        }
    }

    // Stoppa il pub
    public void stopPub(){
        try{
        if (client.isConnected())
            client.disconnect();
        System.out.println("Publisher " + clientId + " disconnected");
    } catch (MqttException me ) {
        System.out.println("reason " + me.getReasonCode());
        System.out.println("msg " + me.getMessage());
        System.out.println("loc " + me.getLocalizedMessage());
        System.out.println("cause " + me.getCause());
        System.out.println("excep " + me);
        me.printStackTrace();
    }

    }

    public void sendMeasurements(ArrayList<Measurement> list){
        try {
            for (Measurement m : list) {
                String payload = new Gson().toJson(m);
                MqttMessage message = new MqttMessage(payload.getBytes());
                // Set the QoS on the Message
                message.setQos(qos);
                //System.out.println(clientId + " Publishing message: " + payload + " ...");
                client.publish(topic, message);
                //System.out.println(clientId + " Message published");
            }
        } catch (MqttException me ) {
            System.out.println("reason " + me.getReasonCode());
            System.out.println("msg " + me.getMessage());
            System.out.println("loc " + me.getLocalizedMessage());
            System.out.println("cause " + me.getCause());
            System.out.println("excep " + me);
            me.printStackTrace();
        }
    }

    public void changeStop(){this.stop = true;}

    public void run(){
        startPub();
        while(!stop){
            try{
                Thread.sleep(15000);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
            if(!stop)
                sendMeasurements(sensor.getAverageList());
        }
        stopPub();
    }
}
