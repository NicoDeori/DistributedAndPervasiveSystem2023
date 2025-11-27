package NetworkGrpc;

import CleaningRobot.CleaningRobot;
import com.network.GrpcServices;
import com.network.QuitServiceGrpc;
import io.grpc.stub.StreamObserver;

public class QuitServiceImpl extends QuitServiceGrpc.QuitServiceImplBase {
    private CleaningRobot cleaningRobot;

    public QuitServiceImpl(CleaningRobot cleaningRobot){
        this.cleaningRobot = cleaningRobot;
    }

    @Override
    public void quit(GrpcServices.QuitMessage request, StreamObserver<GrpcServices.QuitResponse> responseObserver) {
        // Rimuove dalla lista
        synchronized (cleaningRobot.getRobotListLock()) {
            for (CleaningRobot r : cleaningRobot.getRobotList()) {
                if (r.getId() == request.getId())
                    cleaningRobot.getRobotList().remove(r);
            }
        }
        GrpcServices.QuitResponse reply = GrpcServices.QuitResponse.newBuilder().setOk("ok").build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}
