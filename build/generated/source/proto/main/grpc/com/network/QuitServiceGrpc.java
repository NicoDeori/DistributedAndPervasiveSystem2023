package com.network;

import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.25.0)",
    comments = "Source: GrpcServices.proto")
public final class QuitServiceGrpc {

  private QuitServiceGrpc() {}

  public static final String SERVICE_NAME = "QuitService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.network.GrpcServices.QuitMessage,
      com.network.GrpcServices.QuitResponse> getQuitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "quit",
      requestType = com.network.GrpcServices.QuitMessage.class,
      responseType = com.network.GrpcServices.QuitResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.network.GrpcServices.QuitMessage,
      com.network.GrpcServices.QuitResponse> getQuitMethod() {
    io.grpc.MethodDescriptor<com.network.GrpcServices.QuitMessage, com.network.GrpcServices.QuitResponse> getQuitMethod;
    if ((getQuitMethod = QuitServiceGrpc.getQuitMethod) == null) {
      synchronized (QuitServiceGrpc.class) {
        if ((getQuitMethod = QuitServiceGrpc.getQuitMethod) == null) {
          QuitServiceGrpc.getQuitMethod = getQuitMethod =
              io.grpc.MethodDescriptor.<com.network.GrpcServices.QuitMessage, com.network.GrpcServices.QuitResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "quit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.network.GrpcServices.QuitMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.network.GrpcServices.QuitResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QuitServiceMethodDescriptorSupplier("quit"))
              .build();
        }
      }
    }
    return getQuitMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static QuitServiceStub newStub(io.grpc.Channel channel) {
    return new QuitServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static QuitServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new QuitServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static QuitServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new QuitServiceFutureStub(channel);
  }

  /**
   */
  public static abstract class QuitServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void quit(com.network.GrpcServices.QuitMessage request,
        io.grpc.stub.StreamObserver<com.network.GrpcServices.QuitResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getQuitMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQuitMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.network.GrpcServices.QuitMessage,
                com.network.GrpcServices.QuitResponse>(
                  this, METHODID_QUIT)))
          .build();
    }
  }

  /**
   */
  public static final class QuitServiceStub extends io.grpc.stub.AbstractStub<QuitServiceStub> {
    private QuitServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private QuitServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QuitServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new QuitServiceStub(channel, callOptions);
    }

    /**
     */
    public void quit(com.network.GrpcServices.QuitMessage request,
        io.grpc.stub.StreamObserver<com.network.GrpcServices.QuitResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getQuitMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class QuitServiceBlockingStub extends io.grpc.stub.AbstractStub<QuitServiceBlockingStub> {
    private QuitServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private QuitServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QuitServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new QuitServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.network.GrpcServices.QuitResponse quit(com.network.GrpcServices.QuitMessage request) {
      return blockingUnaryCall(
          getChannel(), getQuitMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class QuitServiceFutureStub extends io.grpc.stub.AbstractStub<QuitServiceFutureStub> {
    private QuitServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private QuitServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QuitServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new QuitServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.network.GrpcServices.QuitResponse> quit(
        com.network.GrpcServices.QuitMessage request) {
      return futureUnaryCall(
          getChannel().newCall(getQuitMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUIT = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final QuitServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(QuitServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUIT:
          serviceImpl.quit((com.network.GrpcServices.QuitMessage) request,
              (io.grpc.stub.StreamObserver<com.network.GrpcServices.QuitResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class QuitServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    QuitServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.network.GrpcServices.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("QuitService");
    }
  }

  private static final class QuitServiceFileDescriptorSupplier
      extends QuitServiceBaseDescriptorSupplier {
    QuitServiceFileDescriptorSupplier() {}
  }

  private static final class QuitServiceMethodDescriptorSupplier
      extends QuitServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    QuitServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (QuitServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new QuitServiceFileDescriptorSupplier())
              .addMethod(getQuitMethod())
              .build();
        }
      }
    }
    return result;
  }
}
