package tz.co.saikolojia.saikolojiakiganjani.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tz.co.saikolojia.saikolojiakiganjani.model.MessageRequestDto;
import tz.co.saikolojia.saikolojiakiganjani.model.ResponseMessage;
import tz.co.saikolojia.saikolojiakiganjani.service.BulkSmsIntegrationService;
import tz.co.saikolojia.saikolojiakiganjani.utils.Response;

@RestController
@RequestMapping(path = "/api/v1/sms")
public class BulkSmsController {

    @Autowired
    private BulkSmsIntegrationService bulkSmsIntegrationService;

    @PostMapping(path = "/send")
    public ResponseEntity<?> sendSmsFromWeb(@RequestBody MessageRequestDto requestDto){
        Response<ResponseMessage> sentMessage = bulkSmsIntegrationService.sendMessage(requestDto);
        return ResponseEntity.ok().body(sentMessage);
    }

}
