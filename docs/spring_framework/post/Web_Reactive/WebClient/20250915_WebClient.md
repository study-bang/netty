# Spring Framework

## WebClient
- reference doc: <a href="https://docs.spring.io/spring-framework/reference/web/webflux-webclient.html" target="_blank">WebClient</a>

Spring WebFlux에는 HTTP 요청을 수행할 수 있는 클라이언트가 포함되어 있습니다.
`WebClient`는 Reactor 기반의 함수형 유창한(fluent) API를 제공하여 스레드나 동시성 문제를 직접 다루지 않고도 비동기 로직을 선언적으로 구성할 수 있습니다(자세한 내용은 리액티브 라이브러리 참조).
WebClient는 완전히 논블로킹 방식이며, 스트리밍을 지원하고, 서버 측에서 요청과 응답 내용을 인코딩 및 디코딩하는 데 사용되는 동일한 코덱을 활용합니다.

`WebClient`는 요청을 수행하기 위해 HTTP 클라이언트 라이브러리가 필요합니다. 다음과 같은 라이브러리가 기본적으로 지원됩니다:

- Reactor Netty
- JDK HttpClient
- Jetty Reactive HttpClient
- Apache HttpComponents
- 그 외 라이브러리는 ClientHttpConnector를 통해 연결할 수 있습니다.

### 섹션 요약
- 설정(Configuration)
- retrieve()
- Exchange
- 요청 본문(Request Body)
- 필터(Filters)
- 속성(Attributes)
- 컨텍스트(Context)
- 동기적 사용(Synchronous Use)
- 테스트(Testing)