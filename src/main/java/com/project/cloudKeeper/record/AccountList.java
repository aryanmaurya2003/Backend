package com.project.cloudKeeper.record;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountList {
    private List<AccountDTO> accounts;
    private String message;
}
