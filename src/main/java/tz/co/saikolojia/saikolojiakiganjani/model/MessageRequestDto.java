package tz.co.saikolojia.saikolojiakiganjani.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessageRequestDto {
    private static final long serialVersionUID = 1L;
    private String source_addr;
    private Integer encoding;
    private String message;
    private List<Recipient> recipients;

}
