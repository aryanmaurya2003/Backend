package com.project.cloudKeeper.record;

import lombok.Data;
import org.aspectj.bridge.Message;
@Data
public class ErrorDTO {
    private String message;
    private boolean success=false;
    public ErrorDTO(String message){
        this.message=message;
    }
}
