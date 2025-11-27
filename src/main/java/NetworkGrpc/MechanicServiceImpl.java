package NetworkGrpc;

import CleaningRobot.CleaningRobot;
import com.network.GrpcServices;
import com.network.MechanicServiceGrpc;
import io.grpc.stub.StreamObserver;

public class MechanicServiceImpl extends MechanicServiceGrpc.MechanicServiceImplBase {
    CleaningRobot cleaningRobot;
    public MechanicServiceImpl(CleaningRobot cleaningRobot){
        this.cleaningRobot = cleaningRobot;
    }

    @Override
    public void mechanic(GrpcServices.MechanicMessage request, StreamObserver<GrpcServices.MechanicResponse> responseObserver) {
        // Gestisci la coda ciao
        if(!cleaningRobot.isNeedFix()){
            
        }
    }
}
