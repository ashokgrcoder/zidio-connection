package com.zidio_connection_Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidio_connection_Entity.Jobseeker;

@Repository
public interface JobseekersRepository extends JpaRepository<Jobseeker , Long> {

    Optional<Jobseeker>findByid(Long id);
    Optional<Jobseeker>findByuserId(Long userId);
    Optional<Jobseeker>findByUserName(String userName);
    Optional<Jobseeker>findByUserEmail(String userEmail);
    Optional<Jobseeker>findBycollegeName(String collegeName);
    Optional<Jobseeker> findByunivercityName(String univercityName);
    Optional<Jobseeker> findByCourceName(String courceName);
    Optional<Jobseeker>findBypassoutyear(String passoutyear);
    Optional<Jobseeker>findByskills(String skills);
    Optional<Jobseeker>findByresumeurl(String resumeUrl);

}