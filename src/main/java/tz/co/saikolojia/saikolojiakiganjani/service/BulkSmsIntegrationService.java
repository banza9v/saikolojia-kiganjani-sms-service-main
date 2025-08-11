package tz.co.saikolojia.saikolojiakiganjani.service;

import tz.co.saikolojia.saikolojiakiganjani.model.MessageRequestDto;
import tz.co.saikolojia.saikolojiakiganjani.model.ResponseMessage;
import tz.co.saikolojia.saikolojiakiganjani.utils.Response;

public interface BulkSmsIntegrationService {

    Response<ResponseMessage> sendMessage(MessageRequestDto requestDto);

}
