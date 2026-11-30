package hello.typeconverters.controller;

import hello.typeconverters.type.IpPort;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 주의 사항
 * -> 우리가 여기서 다루는 것은 HTTP 요청 파라미터(GET 쿼리 스트링, HTML Form)의 형변환을 다룬다.
 * Spring Type Converter는 HTTP 요청 파라미터, HttpMessageConverter는 API 요청 데이터임에 주의!
 * 스프링은 Converter 인터페이스를 제공하여 개발자가 만든 자료형(ex. 사용자 정의 클래스)에 대해 자동으로 형변환할 수 있게
 * 해놓았다(다음 시간에 학습)
 */

@Slf4j
@RestController
public class HelloController {

    // ex) 요청 URL : ...hello-v1?data=10
    @GetMapping("/hello-v1")
    public String helloV1(HttpServletRequest request) {
        // HTTP 요청 파라미터(!=API 데이터)는 모두 문자열로 반환된다.
        String data = request.getParameter("data"); // 문자열 타입(ex."10")
        Integer intData = Integer.valueOf(data); // 숫자형 타입으로 변환(ex.10)
        System.out.println("intData = " + intData);
        return "ok";
    }

    // ex) 요청 URL : ...hello-v1?data=10
    @GetMapping("/hello-v2")
    public String helloV2(@RequestParam Integer data){
        // 스프링은 HTTP 요청 파라미터의 경우 내부에서 자동으로 문자열을 Integer 타입으로 형변환
        // -> 스프링 타입 컨버터가 적용된 거임!(API의 경우는 HttpMessageConverter가 적용)
        System.out.println("data = " + data);
        return "ok";
    }

    @GetMapping("ip-port")
    public String ipPort(@RequestParam IpPort ipPort) {
        System.out.println("ipPort.getIp() = " + ipPort.getIp());
        System.out.println("ipPort.getPort() = " + ipPort.getPort());
        return "ok";
    }
}
