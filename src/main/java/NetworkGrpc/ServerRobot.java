package NetworkGrpc;

import CleaningRobot.CleaningRobot;
import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class ServerRobot extends Thread{
    CleaningRobot cleaningRobot;
    private Server server;

    public ServerRobot(CleaningRobot cleaningRobot){
        this.cleaningRobot = cleaningRobot;
    }

    public void run(){
        try {
            server = ServerBuilder.forPort(cleaningRobot.getPort())
                    .addService(new PresentationServiceImpl(cleaningRobot))
                    .addService(new QuitServiceImpl(cleaningRobot))
                    .addService(new MechanicServiceImpl(cleaningRobot))
                    .build();
            server.start();

            System.out.println("Server started!");

            server.awaitTermination();

        } catch (IOException e) {

            e.printStackTrace();

        } catch (InterruptedException e) {

            e.printStackTrace();

        }
    }
}
