package com.example.spring.openai;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
public class OpenAiService {

    private final WebClient webClient;

    @Value("${openai.api-key}")
    private String apiKey;

    @Value("${openai.model}")
    private String model;

    public OpenAiService(WebClient.Builder webClientBuilder) {
        // https://api.openai.com/v1/chat/completions
        this.webClient = webClientBuilder.baseUrl("https://api.openai.com/v1").build();
        // this.webClient = webClientBuilder.baseUrl("https://api.openai.com/v1/chat/completions").build();
    }

    public Flux<String> streamChat(String userMessage) {
        Map<String, Object> request = Map.of(
            "model", model,
            "messages", new Object[]{
                Map.of("role", "system", "content", "You are a helpful assistant."), // 모델의 성격과 기본 지침
                Map.of("role", "user", "content", userMessage) // 실제 사용자 입력 메시지
            },
            "stream", true // 스트리밍 모드 활성화
        );

        log.info("userMessage={}, request={}", userMessage, request);

        return this.webClient.post()
                            .uri("/chat/completions")   // 최종 호출 URL: https://api.openai.com/v1/chat/completions
                            .header("Authorization", "Bearer " + apiKey) // 인증
                            .contentType(MediaType.APPLICATION_JSON)     // 요청 데이터 형식, JSON
                            .bodyValue(request)                          // 실제 요청 데이터, JSON Body
                            .accept(MediaType.TEXT_EVENT_STREAM)         // 응답을 SSE(Server-Sent Events)로 받음, 서버가 응답을 주는 방식
                            .retrieve()
                            .bodyToFlux(String.class)                    // Flux<String> 스트리밍으로 변환
                            ;
                            // .filter(data -> !data.equals("[DONE]"));     // 마지막 [DONE] 이벤트 제거, OpenAI 스트리밍 응답 마지막에 오는 이벤트
    }

    public Mono<String> monoChat(String userMessage) {
        Map<String, Object> request = Map.of(
            "model", model,
            "messages", new Object[]{
                Map.of("role", "system", "content", "You are a helpful assistant."), // 모델의 성격과 기본 지침
                Map.of("role", "user", "content", userMessage) // 실제 사용자 입력 메시지
            },
            "stream", false
        );

        log.info("userMessage={}, request={}", userMessage, request);

        return this.webClient.post()
                            .uri("/chat/completions")   // 최종 호출 URL: https://api.openai.com/v1/chat/completions
                            .header("Authorization", "Bearer " + apiKey) // 인증
                            .contentType(MediaType.APPLICATION_JSON)     // 요청 데이터 형식, JSON
                            .bodyValue(request)                          // 실제 요청 데이터, JSON Body
                            .accept(MediaType.APPLICATION_JSON)         // 응답을 SSE(Server-Sent Events)로 받음, 서버가 응답을 주는 방식
                            .retrieve()
                            .bodyToMono(String.class)                    // Flux<String> 스트리밍으로 변환
                            ;
                            // .filter(data -> !data.equals("[DONE]"));     // 마지막 [DONE] 이벤트 제거, OpenAI 스트리밍 응답 마지막에 오는 이벤트
    }

    // Raw 데이터 스트리밍 (lines)
    public Flux<String> linesChat(String userMessage) {
        Map<String, Object> request = Map.of(
            "model", model,
            "messages", new Object[]{
                Map.of("role", "system", "content", "You are a helpful assistant."), // 모델의 성격과 기본 지침
                Map.of("role", "user", "content", userMessage) // 실제 사용자 입력 메시지
            },
            "stream", true // 스트리밍 모드 활성화
        );

        log.info("userMessage={}, request={}", userMessage, request);

        return this.webClient.post()
                            .uri("/chat/completions")   // 최종 호출 URL: https://api.openai.com/v1/chat/completions
                            .header("Authorization", "Bearer " + apiKey) // 인증
                            .contentType(MediaType.APPLICATION_JSON)     // 요청 데이터 형식, JSON
                            .bodyValue(request)                          // 실제 요청 데이터, JSON Body
                            .accept(MediaType.TEXT_EVENT_STREAM)         // 응답을 SSE(Server-Sent Events)로 받음, 서버가 응답을 주는 방식
                            .retrieve()
                            .bodyToFlux(String.class)                    // Flux<String> 스트리밍으로 변환

                            // .flatMap(line -> Flux.fromArray(line.split("\n"))) // 줄 단위로 잘라서
                            // .filter(line -> line.startsWith("data:"))                // "data:" 만 추출
                            // .map(line -> {
                            //     log.info(line);
                            //     line = line.substring(5).trim();
                            //     log.info(line);
                            //     return line;
                            // })                   // "data:" 제거
                            // .filter(data -> !data.equals("[DONE]"))     // 마지막 [DONE] 이벤트 제거, OpenAI 스트리밍 응답 마지막에 오는 이벤트
                            .map(jsonStr -> {
                                try {
                                    // log.info("jsonStr={}", jsonStr);
                                    Map<String, Object> map = new ObjectMapper().readValue(jsonStr, Map.class);
                                    // log.info("map={}", map);
                                    var choices = (List<Map<String, Object>>) map.get("choices");
                                    var delta = (Map<String, Object>) choices.get(0).get("delta");
                                    // log.info("choices={}", choices);
                                    return (String) delta.getOrDefault("content", "");
                                } catch (Exception e) {
                                    return "";
                                }
                            })
                            // // 빈 문자열 제거
                            // .filter(s -> !s.isEmpty())
                            ;
    }

    // Jackson으로 직접 파싱
    public Mono<Map> monoMapOrDtoChat(String userMessage) {
        Map<String, Object> request = Map.of(
            "model", model,
            "messages", new Object[]{
                Map.of("role", "system", "content", "You are a helpful assistant."), // 모델의 성격과 기본 지침
                Map.of("role", "user", "content", userMessage) // 실제 사용자 입력 메시지
            },
            "stream", false
        );

        log.info("userMessage={}, request={}", userMessage, request);

        return this.webClient.post()
                            .uri("/chat/completions")   // 최종 호출 URL: https://api.openai.com/v1/chat/completions
                            .header("Authorization", "Bearer " + apiKey) // 인증
                            .contentType(MediaType.APPLICATION_JSON)     // 요청 데이터 형식, JSON
                            .bodyValue(request)                          // 실제 요청 데이터, JSON Body
                            .accept(MediaType.APPLICATION_JSON)         // 응답을 SSE(Server-Sent Events)로 받음, 서버가 응답을 주는 방식
                            .retrieve()
                            .bodyToMono(Map.class)                    // Flux<String> 스트리밍으로 변환
                            ;
                            // .filter(data -> !data.equals("[DONE]"));     // 마지막 [DONE] 이벤트 제거, OpenAI 스트리밍 응답 마지막에 오는 이벤트
    }

    // WebClient.exchangeToFlux/Mono 활용
    public Flux<String> exchangeToFluxChat(String userMessage) {
        Map<String, Object> request = Map.of(
            "model", model,
            "messages", new Object[]{
                Map.of("role", "system", "content", "You are a helpful assistant."), // 모델의 성격과 기본 지침
                Map.of("role", "user", "content", userMessage) // 실제 사용자 입력 메시지
            },
            "stream", true
        );

        log.info("userMessage={}, request={}", userMessage, request);

        return this.webClient.post()
                            .uri("/chat/completions")   // 최종 호출 URL: https://api.openai.com/v1/chat/completions
                            .header("Authorization", "Bearer " + apiKey) // 인증
                            .contentType(MediaType.APPLICATION_JSON)     // 요청 데이터 형식, JSON
                            .bodyValue(request)                          // 실제 요청 데이터, JSON Body
                            .accept(MediaType.TEXT_EVENT_STREAM)         // 응답을 SSE(Server-Sent Events)로 받음, 서버가 응답을 주는 방식
                            .exchangeToFlux(response -> response.bodyToFlux(String.class))
                            ;
    }

    // WebClient.exchangeToFlux/Mono 활용
    public Mono<String> exchangeToMonoChat(String userMessage) {
        Map<String, Object> request = Map.of(
            "model", model,
            "messages", new Object[]{
                Map.of("role", "system", "content", "You are a helpful assistant."), // 모델의 성격과 기본 지침
                Map.of("role", "user", "content", userMessage) // 실제 사용자 입력 메시지
            },
            "stream", false
        );

        log.info("userMessage={}, request={}", userMessage, request);

        return this.webClient.post()
                            .uri("/chat/completions")   // 최종 호출 URL: https://api.openai.com/v1/chat/completions
                            .header("Authorization", "Bearer " + apiKey) // 인증
                            .contentType(MediaType.APPLICATION_JSON)     // 요청 데이터 형식, JSON
                            .bodyValue(request)                          // 실제 요청 데이터, JSON Body
                            .accept(MediaType.APPLICATION_JSON)         // 응답을 SSE(Server-Sent Events)로 받음, 서버가 응답을 주는 방식
                            .exchangeToMono(response -> response.bodyToMono(String.class))
                            ;
    }

}

/**
정리

### role
- system: 모델의 기본 성격/규칙
- user: 사용자 입력

### contentType → 내가 보내는 요청의 포맷 (JSON으로 보낸다)
### bodyValue(request) → 실제 JSON 요청 바디 (자바 객체를 JSON으로 직렬화)
### accept(TEXT_EVENT_STREAM) → 응답을 SSE 방식으로 받겠다 (스트리밍 모드)
### filter([DONE]) → OpenAI가 보내는 종료 신호는 빼고 실제 텍스트만 받겠다

단일 응답 → .accept(MediaType.APPLICATION_JSON) + stream: false
스트리밍 응답 (추천) → .accept(MediaType.TEXT_EVENT_STREAM) + stream: true

*/

