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
 * <pre>
 * Messaggio broadcast inviato a tutti i robot presenti nel network
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.25.0)",
    comments = "Source: GrpcServices.proto")
public final class PresentationServiceGrpc {

  private PresentationServiceGrpc() {}

  public static final String SERVICE_NAME = "PresentationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.network.GrpcServices.PresentationMessage,
      com.network.GrpcServices.PresentationResponse> getPresentationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "presentation",
      requestType = com.network.GrpcServices.PresentationMessage.class,
      responseType = com.network.GrpcServices.PresentationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.network.GrpcServices.PresentationMessage,
      com.network.GrpcServices.PresentationResponse> getPresentationMethod() {
    io.grpc.MethodDescriptor<com.network.GrpcServices.PresentationMessage, com.network.GrpcServices.PresentationResponse> getPresentationMethod;
    if ((getPresentationMethod = PresentationServiceGrpc.getPresentationMethod) == null) {
      synchronized (PresentationServiceGrpc.class) {
        if ((getPresentationMethod = PresentationServiceGrpc.getPresentationMethod) == null) {
          PresentationServiceGrpc.getPresentationMethod = getPresentationMethod =
              io.grpc.MethodDescriptor.<com.network.GrpcServices.PresentationMessage, com.network.GrpcServices.PresentationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "presentation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.network.GrpcServices.PresentationMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.network.GrpcServices.PresentationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PresentationServiceMethodDescriptorSupplier("presentation"))
              .build();
        }
      }
    }
    return getPresentationMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PresentationServiceStub newStub(io.grpc.Channel channel) {
    return new PresentationServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PresentationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new PresentationServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PresentationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new PresentationServiceFutureStub(channel);
  }

  /**
   * <pre>
   * Messaggio broadcast inviato a tutti i robot presenti nel network
   * </pre>
   */
  public static abstract class PresentationServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void presentation(com.network.GrpcServices.PresentationMessage request,
        io.grpc.stub.StreamObserver<com.network.GrpcServices.PresentationResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getPresentationMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPresentationMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.network.GrpcServices.PresentationMessage,
                com.network.GrpcServices.PresentationResponse>(
                  this, METHODID_PRESENTATION)))
          .build();
    }
  }

  /**
   * <pre>
   * Messaggio broadcast inviato a tutti i robot presenti nel network
   * </pre>
   */
  public static final class PresentationServiceStub extends io.grpc.stub.AbstractStub<PresentationServiceStub> {
    private PresentationServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PresentationServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PresentationServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PresentationServiceStub(channel, callOptions);
    }

    /**
     */
    public void presentation(com.network.GrpcServices.PresentationMessage request,
        io.grpc.stub.StreamObserver<com.network.GrpcServices.PresentationResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getPresentationMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * Messaggio broadcast inviato a tutti i robot presenti nel network
   * </pre>
   */
  public static final class PresentationServiceBlockingStub extends io.grpc.stub.AbstractStub<PresentationServiceBlockingStub> {
    private PresentationServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PresentationServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PresentationServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PresentationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.network.GrpcServices.PresentationResponse presentation(com.network.GrpcServices.PresentationMessage request) {
      return blockingUnaryCall(
          getChannel(), getPresentationMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * Messaggio broadcast inviato a tutti i robot presenti nel network
   * </pre>
   */
  public static final class PresentationServiceFutureStub extends io.grpc.stub.AbstractStub<PresentationServiceFutureStub> {
    private PresentationServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PresentationServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PresentationServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PresentationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.network.GrpcServices.PresentationResponse> presentation(
        com.network.GrpcServices.PresentationMessage request) {
      return futureUnaryCall(
          getChannel().newCall(getPresentationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PRESENTATION = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PresentationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PresentationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PRESENTATION:
          serviceImpl.presentation((com.network.GrpcServices.PresentationMessage) request,
              (io.grpc.stub.StreamObserver<com.network.GrpcServices.PresentationResponse>) responseObserver);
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

  private static abstract class PresentationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PresentationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.network.GrpcServices.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PresentationService");
    }
  }

  private static final class PresentationServiceFileDescriptorSupplier
      extends PresentationServiceBaseDescriptorSupplier {
    PresentationServiceFileDescriptorSupplier() {}
  }

  private static final class PresentationServiceMethodDescriptorSupplier
      extends PresentationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PresentationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PresentationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PresentationServiceFileDescriptorSupplier())
              .addMethod(getPresentationMethod())
              .build();
        }
      }
    }
    return result;
  }
}
