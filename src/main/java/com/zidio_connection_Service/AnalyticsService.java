package com.zidio_connection_Service;

import org.springframework.stereotype.Service;

import com.zidio_connection_DTO.ApplicationStatusDTO;
import com.zidio_connection_DTO.JobStatusDTO;
import com.zidio_connection_DTO.UserStatusDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnalyticsService {


    public UserStatusDTO fetchUserStatus() {

        UserStatusDTO userStatus = new UserStatusDTO();

        userStatus.setTotalJobseekers(1000);
        userStatus.setTotalRecruiters(500);
        userStatus.setBlockedUsers(50);

        return userStatus;
    }

    public JobStatusDTO fetchJobStatus() {

        JobStatusDTO jobStatus = new JobStatusDTO();

        jobStatus.setTotalJobs(10000);
        jobStatus.setFullTimes(5000);
        jobStatus.setInternships(1000);
        jobStatus.setContractual(500);
        jobStatus.setPartTime(500);
        jobStatus.setFreelance(500);

        return jobStatus;


    }


    public ApplicationStatusDTO fetchApplicationStatus() {

        ApplicationStatusDTO applications = new ApplicationStatusDTO();

        applications.setTotalJobApplications(1000);
        applications.setShrortlisted(750);
        applications.setRejected(100);
        applications.setPendingApplications(100);
        applications.setInterviewProcess(100);


        return applications;
    }


}
