package NetworkGrpc;
import CleaningRobot.CleaningRobot;
import com.network.PresentationServiceGrpc;
import com.network.GrpcServices;
import io.grpc.stub.StreamObserver;

public class PresentationServiceImpl extends PresentationServiceGrpc.PresentationServiceImplBase {
    private CleaningRobot cleaningRobot;

    public PresentationServiceImpl(CleaningRobot cleaningRobot) {
        this.cleaningRobot = cleaningRobot;
    }

    @Override
    public void presentation(GrpcServices.PresentationMessage request, StreamObserver<GrpcServices.PresentationResponse> responseObserver) {
        // Aggiorna la lista dei robot con il nuovo robot che si è presentato
        synchronized (cleaningRobot.getRobotListLock()) {
            cleaningRobot.getRobotList().add(new CleaningRobot(request.getId(), request.getIp(), request.getPort()));
        }
        // Rimanda un ok
        GrpcServices.PresentationResponse reply = GrpcServices.PresentationResponse.newBuilder().setOk("ok").build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}
