### Responses
모델 응답을 생성하기 위한 OpenAI의 가장 발전된 인터페이스.
텍스트와 이미지 입력, 텍스트 출력 지원.
이전 응답의 출력을 입력으로 사용하여 모델과의 상태 있는 상호작용을 생성할 수 있음.
파일 검색, 웹 검색, 컴퓨터 사용 등 내장 도구로 기능 확장 가능.
함수 호출을 통해 외부 시스템과 데이터에 접근 가능.

관련 가이드:
- 빠른 시작
- 텍스트 입력과 출력
- 이미지 입력
- 구조화된 출력
- 함수 호출
- 대화 상태
- 도구로 모델 확장

### 모델 응답 생성

`post https://api.openai.com/v1/responses`

모델 응답을 생성.
텍스트나 이미지 입력을 제공하여 텍스트 또는 JSON 출력을 생성.
모델이 직접 작성한 코드나 웹 검색, 파일 검색과 같은 내장 도구를 호출하도록 할 수도 있음.

#### Request body

- background (boolean, 선택, 기본값: false)
백그라운드에서 모델 응답을 실행할지 여부.

- conversation (string 또는 object, 선택, 기본값: null)
응답이 속하는 대화. 이 대화의 항목은 응답 요청의 입력 앞에 추가됨.

- include (array, 선택)
모델 응답에 추가 데이터를 포함하도록 지정.
예:

web_search_call.action.sources → 웹 검색 도구 호출 소스 포함

code_interpreter_call.outputs → 코드 실행 결과 포함

computer_call_output.output.image_url → 이미지 URL 포함

기타 등등

- input (string 또는 array, 선택)
모델에 제공되는 텍스트, 이미지, 파일 입력.

instructions (string, 선택)
시스템 또는 개발자 메시지.

max_output_tokens (integer, 선택)
응답에서 생성될 수 있는 토큰 수 상한.

max_tool_calls (integer, 선택)
응답에서 호출할 수 있는 도구 호출 수의 최대치.

metadata (map, 선택)
최대 16개의 key-value 쌍으로 구성된 추가 정보 저장.

model (string, 선택)
사용할 모델 ID (예: gpt-4o, o3).

parallel_tool_calls (boolean, 선택, 기본값: true)
도구 호출을 병렬 실행할지 여부.

previous_response_id (string, 선택)
이전 응답 ID. 멀티턴 대화에서 사용.

prompt (object, 선택)
프롬프트 템플릿 참조 및 변수.

prompt_cache_key (string, 선택)
캐시 최적화를 위한 키.

reasoning (object, 선택, gpt-5 및 o-시리즈 전용)
추론 모델 구성 옵션.

safety_identifier (string, 선택)
사용자를 안정적으로 식별하기 위한 문자열.

service_tier (string, 선택, 기본값: auto)
처리 계층 (default, flex, priority 등).

store (boolean, 선택, 기본값: true)
생성된 응답을 저장할지 여부.

stream (boolean, 선택, 기본값: false)
SSE(Server-Sent Events)로 스트리밍 전송 여부.

stream_options (object, 선택)
스트리밍 응답 옵션.

temperature (number, 선택, 기본값: 1)
출력의 무작위성 조절.

text (object, 선택)
텍스트 응답에 대한 구성 옵션.

tool_choice (string 또는 object, 선택)
모델이 사용할 도구 선택 방식.

tools (array, 선택)
모델이 호출할 수 있는 도구 배열.

top_logprobs (integer, 선택)
각 토큰 위치에서 상위 N개의 후보와 로그 확률 반환.

top_p (number, 선택, 기본값: 1)
nucleus sampling 확률 질량 상한.

truncation (string, 선택, 기본값: disabled)
입력이 모델 컨텍스트 창 크기를 초과할 때 잘라내는 방식.

user (string, 사용 중단됨)
safety_identifier와 prompt_cache_key로 대체됨.