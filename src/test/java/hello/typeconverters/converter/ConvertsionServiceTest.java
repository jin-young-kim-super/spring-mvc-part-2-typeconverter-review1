package hello.typeconverters.converter;

import hello.typeconverters.type.IpPort;
import org.junit.jupiter.api.Test;
import org.springframework.core.convert.support.DefaultConversionService;

import static org.assertj.core.api.Assertions.assertThat;

public class ConvertsionServiceTest {

    @Test
    void conversionService() {

        // 컨버터 등록
        DefaultConversionService conversionService = new DefaultConversionService();
        conversionService.addConverter(new StringToIntegerConverter());
        conversionService.addConverter(new IntegerToStringConverter());
        conversionService.addConverter(new StringToIpPortConverter());
        conversionService.addConverter(new IpPortToStringConverter());

        /**
         * 컨버터 사용
         */
        // StringToIntegerConverter 사용
        // -> [source : "10", target : Integer.class]를 보고 등록된 컨버터 중 지원하는 컨버터를 찾는다.
        Integer result1 = conversionService.convert("10", Integer.class);
        System.out.println("result1 = " + result1);
        assertThat(result1).isEqualTo(10);

        //IntegerToStringConverter 사용
        // -> [source : 10, target : String.class]를 보고 등록된 컨버터 중 지원하는 컨버터를 탐색
        String result2 = conversionService.convert(10, String.class);
        System.out.println("result2 = " + result2);
        assertThat(result2).isEqualTo("10");

        // StringToIpPortConverter 사용
        // -> [source : "127.0.0.0.1:8080", target : IpPort.class]를 보고 등록된 컨버터 중 지원하는 컨버터를 탐색
        IpPort result3 = conversionService.convert("127.0.0.0.1:8080", IpPort.class);
        System.out.println("result3 = " + result3);
        assertThat(result3).isEqualTo(new IpPort("127.0.0.0.1",8080));
    }
}
