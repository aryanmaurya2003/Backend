package com.project.cloudKeeper.record;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.project.cloudKeeper.entity.User;
import lombok.Data;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDTO {

    private Object userResponse;

    private String message;
    private boolean success;
}
