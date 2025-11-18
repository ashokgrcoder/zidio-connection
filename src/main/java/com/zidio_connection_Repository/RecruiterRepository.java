package com.zidio_connection_Repository;

import java.util.Optional;
import com.zidio_connection_Entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface RecruiterRepository extends JpaRepository<Recruiter,Long> {
    Optional<Recruiter>findByuserId(Long userID);
}
