package com.zidio_connection_Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio_connection_DTO.JobPostDTO;
import com.zidio_connection_Entity.JobPost;
import com.zidio_connection_Enum.JobType;
import com.zidio_connection_Service.JobPostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobPosts")
@RequiredArgsConstructor
public class JobPostController {

    @Autowired
    private JobPostService jobPostService;

    @PostMapping("/post/{recruiterId}")
    public ResponseEntity<JobPost>postJob(@PathVariable String recruiterId, @RequestBody JobPostDTO dto){
        return ResponseEntity.ok(jobPostService.createJob(recruiterId, dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<JobPost>>getAllJob(){
        return ResponseEntity.ok(jobPostService.getAllJob());
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<JobPost>>getByRecruiter(@PathVariable Long recruiterId){
        return ResponseEntity.ok(jobPostService.getJobByRecruiter(recruiterId));
    }
    @GetMapping("/search/{jobTitle}")
    public ResponseEntity<List<JobPost>>getByJobTitle(@PathVariable String jobTitle){
        return ResponseEntity.ok(jobPostService.getJobByJobTitle(jobTitle));

    }
    @GetMapping("/serach/{jobType}")
    public ResponseEntity<List<JobPost>>getByJobType(@PathVariable JobType jobType){
        return ResponseEntity.ok(jobPostService.getJobByJobType(jobType));
    }
    @GetMapping("/search/{companyName}")
    public ResponseEntity<List<JobPost>>getByCompanyName(@PathVariable String comapanyName){
        return ResponseEntity.ok(jobPostService.searchJobByCompanyName(comapanyName));
    }
    @GetMapping("/{id}")
    public ResponseEntity<JobPost>getById(@PathVariable Long id){
        return ResponseEntity.ok(jobPostService.searchJobByJobId(id));
    }

}
