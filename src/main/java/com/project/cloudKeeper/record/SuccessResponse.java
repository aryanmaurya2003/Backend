package com.project.cloudKeeper.record;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SuccessResponse {
   private String message;
   private boolean success=false;

}
