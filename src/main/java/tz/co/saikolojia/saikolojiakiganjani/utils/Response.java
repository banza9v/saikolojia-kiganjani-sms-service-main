package tz.co.saikolojia.saikolojiakiganjani.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Response<T> {

    private int code;
    private boolean error;
    private T data;
    private String message;

}
