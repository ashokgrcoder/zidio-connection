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

public class JobStatusDTO {

    private int totalJobs;
    private int internships;
    private int fullTimes;
    private int contractual;
    private int partTime;
    private int freelance;

    public int getTotalJobs() {
        return totalJobs;
    }
    public void setTotalJobs(int totalJobs) {
        this.totalJobs = totalJobs;
    }
    public int getInternships() {
        return internships;
    }
    public void setInternships(int internships) {
        this.internships = internships;
    }
    public int getFullTimes() {
        return fullTimes;
    }
    public void setFullTimes(int fullTimes) {
        this.fullTimes = fullTimes;
    }
    public int getContractual() {
        return contractual;
    }
    public void setContractual(int contractual) {
        this.contractual = contractual;
    }
    public int getPartTime() {
        return partTime;
    }
    public void setPartTime(int partTime) {
        this.partTime = partTime;
    }
    public int getFreelance() {
        return freelance;
    }
    public void setFreelance(int freelance) {
        this.freelance = freelance;
    }

}
