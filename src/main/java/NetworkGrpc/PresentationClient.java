package NetworkGrpc;

import CleaningRobot.CleaningRobot;
import com.network.GrpcServices;
import com.network.PresentationServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.concurrent.TimeUnit;

public class PresentationClient extends Thread{
    private CleaningRobot sender;
    private CleaningRobot receiver;
    public PresentationClient(CleaningRobot sender, CleaningRobot receiver){
        this.sender = sender;
        this.receiver = receiver;
    }

    public void run(){

        // Creazione del canale
        final ManagedChannel channel = ManagedChannelBuilder.forTarget(receiver.getIp() + ":" + receiver.getPort())
                .usePlaintext().build();
        PresentationServiceGrpc.PresentationServiceStub stub = PresentationServiceGrpc.newStub(channel);

        // Setting messaggio
        GrpcServices.PresentationMessage presentationMessage = GrpcServices.PresentationMessage.newBuilder().setId(sender.getId())
                .setIp(sender.getIp()).setPort(sender.getPort()).setX(sender.getX()).setY(sender.getY()).build();

        stub.presentation(presentationMessage, new StreamObserver<GrpcServices.PresentationResponse>() {
            @Override
            public void onNext(GrpcServices.PresentationResponse value) {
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
            channel.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
