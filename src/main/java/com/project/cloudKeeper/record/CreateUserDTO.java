package com.project.cloudKeeper.record;

import com.project.cloudKeeper.entity.User;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class CreateUserDTO {
    private User formData;
    private List<Long> assignedList;
}
