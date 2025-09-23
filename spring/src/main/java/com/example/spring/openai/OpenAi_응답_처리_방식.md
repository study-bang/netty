🚩 OpenAI 응답 처리 방식 총정리
1️⃣ 단일 JSON 응답 (stream=false)

요청 시 "stream": false

accept(MediaType.APPLICATION_JSON)

bodyToMono(String.class) → 한 번에 결과 받음

Spring Controller 도 produces = MediaType.APPLICATION_JSON_VALUE

👉 장점: 구조 단순, 파싱 편함
👉 단점: 긴 답변은 응답 끝날 때까지 기다려야 함

2️⃣ SSE 스트리밍 응답 (stream=true)

요청 시 "stream": true

accept(MediaType.TEXT_EVENT_STREAM)

bodyToFlux(String.class) → 토큰 단위로 흘러옴

Controller 도 produces = MediaType.TEXT_EVENT_STREAM_VALUE

👉 장점: 사용자에게 답변이 실시간으로 보임
👉 단점: 구현 복잡, 클라이언트도 SSE 처리 필요

3️⃣ Raw 데이터 스트리밍 (lines)

OpenAI 응답은 사실 text/event-stream 이지만, 꼭 SSE 이벤트로 묶지 않고 한 줄씩 raw text 로 받을 수도 있어요.

return this.webClient.post()
    .uri("/chat/completions")
    .header("Authorization", "Bearer " + apiKey)
    .contentType(MediaType.APPLICATION_JSON)
    .bodyValue(request)
    .accept(MediaType.TEXT_EVENT_STREAM)
    .retrieve()
    .bodyToFlux(String.class) // 여기에 바로 문자열이 아니라,
    .flatMap(line -> Flux.fromArray(line.split("\n"))) // 줄 단위로 잘라서
    .filter(l -> l.startsWith("data:"))                // "data:" 만 추출
    .map(l -> l.substring(5).trim())                   // "data:" 제거
    .filter(l -> !l.equals("[DONE]"));                 // 마지막 제거


👉 장점: data: prefix 제거 가능, 더 세밀한 제어
👉 단점: 직접 파싱 로직을 구현해야 함

4️⃣ Jackson으로 직접 파싱

OpenAI 응답을 바로 Map 이나 DTO 로 받을 수도 있습니다.

public Mono<ChatCompletionResponse> chat(String message) {
    return this.webClient.post()
        .uri("/chat/completions")
        .header("Authorization", "Bearer " + apiKey)
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(request)
        .accept(MediaType.APPLICATION_JSON)
        .retrieve()
        .bodyToMono(ChatCompletionResponse.class);
}


👉 장점: DTO 매핑으로 타입 안정성 확보
👉 단점: 스트리밍(stream=true)에는 부적합 (중간 JSON이 불완전하기 때문)

5️⃣ WebClient.exchangeToFlux/Mono 활용

retrieve() 대신 exchangeToMono / exchangeToFlux 를 쓰면 응답 전체(ResponseEntity) 에 더 세밀하게 접근할 수 있어요.

return this.webClient.post()
    .uri("/chat/completions")
    .header("Authorization", "Bearer " + apiKey)
    .contentType(MediaType.APPLICATION_JSON)
    .bodyValue(request)
    .accept(MediaType.TEXT_EVENT_STREAM)
    .exchangeToFlux(response -> response.bodyToFlux(String.class));


👉 장점: 헤더, 상태코드까지 자유롭게 활용 가능
👉 단점: 코드 약간 복잡

✅ 최종 요약

단일 응답: Mono<String> + APPLICATION_JSON

스트리밍 응답: Flux<String> + TEXT_EVENT_STREAM

커스텀 처리: 줄 단위 파싱 / DTO 매핑 / exchangeToFlux