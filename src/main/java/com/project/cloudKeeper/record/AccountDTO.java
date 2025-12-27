package com.project.cloudKeeper.record;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountDTO {
    private Long id;
    private String AWS_ID;
    private String AccountName;
    private String ARN_Name;

}
