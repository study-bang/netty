package com.example.spring.openai;

import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/chat")
public class ChatController {
    private final OpenAiService openAiService;

    /**
data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"role":"assistant","content":"","refusal":null},"logprobs":null,"finish_reason":null}],"obfuscation":"RFVan"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"안"},"logprobs":null,"finish_reason":null}],"obfuscation":"OXOdmQ"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"녕"},"logprobs":null,"finish_reason":null}],"obfuscation":"AdVib6"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"하세요"},"logprobs":null,"finish_reason":null}],"obfuscation":"0yv6"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"!"},"logprobs":null,"finish_reason":null}],"obfuscation":"3oJ0Nb"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":" 어"},"logprobs":null,"finish_reason":null}],"obfuscation":"Znr1o"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"떻"},"logprobs":null,"finish_reason":null}],"obfuscation":"PeovT0"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"게"},"logprobs":null,"finish_reason":null}],"obfuscation":"bycjRn"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":" 도"},"logprobs":null,"finish_reason":null}],"obfuscation":"tbFSn"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"와"},"logprobs":null,"finish_reason":null}],"obfuscation":"0KOzxR"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"드"},"logprobs":null,"finish_reason":null}],"obfuscation":"CMGYa8"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"릴"},"logprobs":null,"finish_reason":null}],"obfuscation":"CY4YrO"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"까"},"logprobs":null,"finish_reason":null}],"obfuscation":"nMY2jV"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"요"},"logprobs":null,"finish_reason":null}],"obfuscation":"rrsHCF"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{"content":"?"},"logprobs":null,"finish_reason":null}],"obfuscation":"uBwRDB"}

data:{"id":"chatcmpl-CIzGNYyNcHhPn8RrmMjnQZi7d0svW","object":"chat.completion.chunk","created":1758641435,"model":"gpt-3.5-turbo-0125","service_tier":"default","system_fingerprint":null,"choices":[{"index":0,"delta":{},"logprobs":null,"finish_reason":"stop"}],"obfuscation":"w"}

data:[DONE]
     */
    // 스트리밍 응답(SSE), 토큰 단위
    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChat(@RequestBody String message) {
        Flux<String> data = openAiService.streamChat(message);
        // 1. subscribe 안하면 값이 안 나옴
        data.subscribe(actual -> log.info("streamChat 결과: {}", actual));
        return data;
    }

    /**
{
  "id": "chatcmpl-CIzFDi3AaQyFbzkGXHuIFKyMEEePi",
  "object": "chat.completion",
  "created": 1758641363,
  "model": "gpt-3.5-turbo-0125",
  "choices": [
    {
      "index": 0,
      "message": {
        "role": "assistant",
        "content": "안녕하세요! 혹시 도와드릴 일이 있나요?",
        "refusal": null,
        "annotations": []
      },
      "logprobs": null,
      "finish_reason": "stop"
    }
  ],
  "usage": {
    "prompt_tokens": 23,
    "completion_tokens": 21,
    "total_tokens": 44,
    "prompt_tokens_details": {
      "cached_tokens": 0,
      "audio_tokens": 0
    },
    "completion_tokens_details": {
      "reasoning_tokens": 0,
      "audio_tokens": 0,
      "accepted_prediction_tokens": 0,
      "rejected_prediction_tokens": 0
    }
  },
  "service_tier": "default",
  "system_fingerprint": null
}
     */
    // 단일 응답
    @PostMapping(value = "/mono", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<String> monoChat(@RequestBody String message) {

        Mono<String> data = openAiService.monoChat(message);
        // 1. subscribe 안하면 값이 안 나옴
        data.subscribe(actual -> log.info("monoChat 결과: {}", actual));
        return data;
    }

    @PostMapping(value = "/lines", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> linesChat(@RequestBody String message) {

        Flux<String> data = openAiService.linesChat(message);
        // 1. subscribe 안하면 값이 안 나옴
        data.subscribe(actual -> log.info("linesChat 결과: {}", actual));
        return data;
    }

    @PostMapping(value = "/monoMap", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<Map> monoMapChat(@RequestBody String message) {

        Mono<Map> data = openAiService.monoMapOrDtoChat(message);
        // 1. subscribe 안하면 값이 안 나옴
        data.subscribe(actual -> log.info("monoMapOrDtoChat 결과: {}", actual));
        return data;
    }

    @PostMapping(value = "/exchangeToMono", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<String> exchangeToMonoChat(@RequestBody String message) {

        Mono<String> data = openAiService.exchangeToMonoChat(message);
        // 1. subscribe 안하면 값이 안 나옴
        data.subscribe(actual -> log.info("exchangeToMonoChat 결과: {}", actual));
        return data;
    }

    @PostMapping(value = "/exchangeToFlux", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> exchangeToFluxChat(@RequestBody String message) {

        Flux<String> data = openAiService.exchangeToFluxChat(message);
        // 1. subscribe 안하면 값이 안 나옴
        data.subscribe(actual -> log.info("exchangeToFluxChat 결과: {}", actual));
        return data;
    }
}
