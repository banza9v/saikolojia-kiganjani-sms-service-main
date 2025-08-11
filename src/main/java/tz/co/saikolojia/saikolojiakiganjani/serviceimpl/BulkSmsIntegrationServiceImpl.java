package tz.co.saikolojia.saikolojiakiganjani.serviceimpl;

import org.apache.tomcat.util.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tz.co.saikolojia.saikolojiakiganjani.model.MessageRequestDto;
import tz.co.saikolojia.saikolojiakiganjani.model.ResponseMessage;
import tz.co.saikolojia.saikolojiakiganjani.service.BulkSmsIntegrationService;
import tz.co.saikolojia.saikolojiakiganjani.utils.Response;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@Service
public class BulkSmsIntegrationServiceImpl implements BulkSmsIntegrationService {

    private final Logger logger = LoggerFactory.getLogger(BulkSmsIntegrationServiceImpl.class);

    @Autowired
    private RestTemplate restTemplate;

    @Value("${tz.co.saikolojia-kiganjani.api-key}")
    private String apiKey;

    @Value("${tz.co.saikolojia-kiganjani.secret-key}")
    private String secretKey;

    @Value("${tz.co.saikolojia-kiganjani.source-address}")
    private String source;

    @Value("${tz.co.saikolojia-kiganjani.downstream-url}")
    private String url;

    @Override
    public Response<ResponseMessage> sendMessage(MessageRequestDto requestDto) {
        ResponseEntity<ResponseMessage> responseEntity = null;
        try {
            requestDto.setSource_addr(source);
            HttpEntity<MessageRequestDto> requestEntity = new HttpEntity<>(requestDto, createHttpHeaders());
            responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, ResponseMessage.class);
            if (responseEntity != null)
                logger.info("RESPONSE FROM SMS API ===> {}", responseEntity.getBody());
            return new Response<>(5000, false, responseEntity.getBody(), "Message sent successfully");
        }catch (Exception e){
            e.printStackTrace();
        }
        return new Response<>(5005, true, null, "Failed to send message");
    }

    private HttpHeaders createHttpHeaders() {
        HttpHeaders headers = new HttpHeaders();
        String auth = apiKey+":"+secretKey;
        byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(StandardCharsets.US_ASCII));
        String authHeader = "Basic "+new String(encodedAuth);
        logger.info("AUTHORIZATION HEADER SENT FOR MASSAGE API ====> {}", authHeader);
        headers.add("Authorization", authHeader);
        return headers;
    }
}
