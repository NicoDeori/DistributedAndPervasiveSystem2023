package NetworkGrpc;

import CleaningRobot.CleaningRobot;
import com.network.GrpcServices;
import com.network.MechanicServiceGrpc;
import com.network.QuitServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.concurrent.TimeUnit;

public class MechanicClient extends Thread{
    private CleaningRobot sender;
    private CleaningRobot receiver;
    public MechanicClient(CleaningRobot sender, CleaningRobot receiver){
        this.sender = sender;
        this.receiver = receiver;
    }

    public void run(){
        // Creazione del canale

        final ManagedChannel channel = ManagedChannelBuilder.forTarget(receiver.getIp() + ":" + receiver.getPort())
                .usePlaintext().build();

        // Setting messaggio
        MechanicServiceGrpc.MechanicServiceStub stub = MechanicServiceGrpc.newStub(channel);
        GrpcServices.MechanicMessage mechanicMessage = GrpcServices.MechanicMessage.newBuilder().setId(sender.getId()).setTs(System.currentTimeMillis()).build();


        stub.mechanic(mechanicMessage, new StreamObserver<GrpcServices.MechanicResponse>() {
            @Override
            public void onNext(GrpcServices.MechanicResponse value) {
            }

            @Override
            public void onError(Throwable t) {
                System.out.println("Error! "+t.getMessage());
            }

            @Override
            public void onCompleted() {
                channel.shutdownNow();
            }
        });

        try {
            channel.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
