package hello.typeconverters.formatter;

import hello.typeconverters.converter.IpPortToStringConverter;
import hello.typeconverters.converter.StringToIpPortConverter;
import hello.typeconverters.type.IpPort;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.format.support.DefaultFormattingConversionService;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Formatter는 ConversionService에 등록 불가
 * -> 대신, FormatterConversionService에 등록해서 사용한다.
 * 우리가 FrontController에서 각 컨트롤러에 따라서 거기에 맞는 어댑터를 만들어서 사용하였듯이
 * FormmaterConversionService에도 각 포맷에 맞는 여러 어댑터가 존재한다.
 */

public class FormattingConversionServiceTest {

    @Test
    void formattingConversionService() {
        DefaultFormattingConversionService conversionService = new DefaultFormattingConversionService();

        // 컨버터 등록
        // -> FormattingConversionService는 ConversionService, ConversionRegistry를 상속받고 있기 때문에
        // 컨버터 사용/등록 기능도 모두 지원한다.
        conversionService.addConverter(new StringToIpPortConverter());
        conversionService.addConverter(new IpPortToStringConverter());

        //포메터 등록
        conversionService.addFormatter(new MyNumberFormatter());


        // 컨버터 사용 : convert()는 ConversionService 인터페이스가 제공하는 기능
        IpPort ipPort = conversionService.convert("127.0.0.1:8080", IpPort.class);
        assertThat(ipPort).isEqualTo(new IpPort("127.0.0.1",8080));

        // 포매터 사용 : converter()는 ConversionService 인터페이스가 제공하는 기능
        String result1 = conversionService.convert(1000, String.class);
        assertThat(result1).isEqualTo("1,000");

        Long result2 = conversionService.convert("1,000", Long.class);
        assertThat(result2).isEqualTo(1000);
    }
}
