package hello.typeconverters;

import hello.typeconverters.converter.*;
import hello.typeconverters.formatter.MyNumberFormatter;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addFormatters(FormatterRegistry registry) {
        // 우선순위에 의해서 포맷터가 적용되기 않기 때문엥 아래 2줄 주석 처리
        // -> 스프링의 우선 순위 : 컨버터 > 포맷터
        //registry.addConverter(new StringToIntegerConverter());
        //registry.addConverter(new IntegerToStringConverter());
        registry.addConverter(new StringToIpPortConverter());
        registry.addConverter(new IpPortToStringConverter());

        // 포맷터 추가(문자열 <-> 숫자)
        registry.addFormatter(new MyNumberFormatter());
    }
}
