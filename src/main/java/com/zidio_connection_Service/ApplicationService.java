package com.zidio_connection_Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio_connection_DTO.ApplicationDTO;
import com.zidio_connection_Entity.Application;
import com.zidio_connection_Enum.ApplicationStatus;
import com.zidio_connection_Repository.ApplicationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    @Autowired
    private ApplicationRepository appRepo;

    public Application apply(String jobseekerId,ApplicationDTO dto) {
        Application app = new Application();

        app.setJobseekerId(jobseekerId);
        app.setRecruiterId(dto.getRecruiterId());
        app.setJobId(dto.getJobId());
        app.setAppliedDate(LocalDateTime.now());
        app.setStatus(dto.getStatus());

        return appRepo.save(app);
    }

    public List<Application>getByJobseekerId(String jobseekerId){
        return appRepo.findByJobseekerId(jobseekerId);
    }
    public List<Application>getByRecruiterId(String recruiterId){return appRepo.findByRecruiterId(recruiterId);}
    public List<Application>getByJobId(Long jobId){
        return appRepo.findByJobId(jobId);
    }
    public Application updateApplicationStatus(Long id,ApplicationStatus status) {
        Application  application = new Application();
        appRepo.findById(id).orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        return appRepo.save(application);
    }
}