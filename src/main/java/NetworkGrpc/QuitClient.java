package NetworkGrpc;

import CleaningRobot.CleaningRobot;
import com.network.GrpcServices;
import com.network.QuitServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.concurrent.TimeUnit;

public class QuitClient extends Thread{
    private CleaningRobot sender;
    private CleaningRobot receiver;
    public QuitClient(CleaningRobot sender, CleaningRobot receiver){
        this.sender = sender;
        this.receiver = receiver;
    }

    public void run() {
        // Creazione del canale
        final ManagedChannel channel = ManagedChannelBuilder.forTarget(receiver.getIp() + ":" + receiver.getPort())
                .usePlaintext().build();
        QuitServiceGrpc.QuitServiceStub stub = QuitServiceGrpc.newStub(channel);

        // Setting messaggio
        GrpcServices.QuitMessage quitMessage = GrpcServices.QuitMessage.newBuilder().setId(sender.getId()).build();

        stub.quit(quitMessage,new StreamObserver<GrpcServices.QuitResponse>() {

            @Override
            public void onNext(GrpcServices.QuitResponse value) {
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
