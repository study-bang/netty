package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class GrpcServerRunner implements ApplicationRunner {

    @Value("${grpc.port:9090}")
    private int grpcPort;

    private Server server;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        server = ServerBuilder.forPort(grpcPort)
                .addService(new HelloServiceImpl())
                .build()
                .start();

        log.info("gRPC Server started on port {}", grpcPort);

        // 별도 스레드에서 awaitTermination 호출
        new Thread(() -> {
            try {
                server.awaitTermination();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        //     if (server != null) {
        //         server.shutdown();
        //     }
        // }));
    }

    @PreDestroy
    public void shutdown() {
        if (server != null) {
            server.shutdown();
        }
    }
}
