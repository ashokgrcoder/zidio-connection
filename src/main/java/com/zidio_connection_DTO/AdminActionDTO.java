package com.zidio_connection_DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminActionDTO {

    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public String getTargterUserId() {
        return targterUserId;
    }

    public void setTargterUserId(String targterUserId) {
        this.targterUserId = targterUserId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    private String adminId;
    private String targterUserId;
    private String action;


}
