package com.zidio_connection_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio_connection_DTO.JobPostDTO;
import com.zidio_connection_Entity.JobPost;
import com.zidio_connection_Enum.JobType;
import com.zidio_connection_Repository.JobPostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobPostService {

    @Autowired
    private JobPostRepository jobPostRepo;

    public JobPost createJob(String recruiterId,JobPostDTO dto) {

        JobPost job = new JobPost();

        job.setRecruiterId(recruiterId);
        job.setCompanyName(dto.getCompanyName());
        job.setJobTitle(dto.getJobTitle());
        job.setJobDescription(dto.getJobDescription());
        job.setJobType(dto.getJobType());
        job.setJobLocation(dto.getJobLocation());
        job.setRemote(dto.getRemote());
        job.setPostedDate(dto.getPostedDate());
        job.setDeadlineDate(dto.getDeadlineDate());

        return jobPostRepo.save(job);

    }

    public List<JobPost>getAllJob(){
        return jobPostRepo.findAll();
    }

    public List<JobPost>getJobByRecruiter(Long recruterId){

        return jobPostRepo.findByRecruiterId(recruterId);
    }

    public List<JobPost>getJobByJobTitle(String jobTitle){
        return jobPostRepo.findByJobTitle(jobTitle);

    }

    public List<JobPost>getJobByJobType(JobType jobType){
        return jobPostRepo.findByJobType(jobType);
    }

    public List<JobPost>searchJobByLocation(String jobLocation){
        return jobPostRepo.findByJobLocation(jobLocation);
    }
    public List<JobPost>searchJobByCompanyName(String comapnyName){
        return jobPostRepo.findByCompanyName(comapnyName);
    }

    public JobPost searchJobByJobId(Long id) {
        return jobPostRepo.findById(id).orElseThrow(()-> new RuntimeException("Job not found"));
    }

}
