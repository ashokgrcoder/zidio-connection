package com.zidio_connection_DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ApplicationStatusDTO {

    private int totalJobApplications;
    private int shrortlisted;
    private int rejected;
    private int pendingApplications;
    private int interviewProcess;


    public int getTotalJobApplications() {
        return totalJobApplications;
    }
    public void setTotalJobApplications(int totalJobApplications) {
        this.totalJobApplications = totalJobApplications;
    }
    public int getShrortlisted() {
        return shrortlisted;
    }
    public void setShrortlisted(int shrortlisted) {
        this.shrortlisted = shrortlisted;
    }
    public int getRejected() {
        return rejected;
    }
    public void setRejected(int rejected) {
        this.rejected = rejected;
    }
    public int getPendingApplications() {
        return pendingApplications;
    }
    public void setPendingApplications(int pendingApplications) {
        this.pendingApplications = pendingApplications;
    }
    public int getInterviewProcess() {
        return interviewProcess;
    }
    public void setInterviewProcess(int interviewProcess) {
        this.interviewProcess = interviewProcess;
    }






}
