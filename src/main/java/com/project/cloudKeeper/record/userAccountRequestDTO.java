package com.project.cloudKeeper.record;

import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class userAccountRequestDTO {
    private Long userid;
    private Set<Long> accountid;
}
