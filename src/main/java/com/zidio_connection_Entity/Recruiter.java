package com.zidio_connection_Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="recruiter")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recruiter {

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getCompanyName() {
        return companyName;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    public String getRecruiterCompanyEmail() {
        return recruiterCompanyEmail;
    }
    public void setRecruiterCompanyEmail(String recruiterCompanyEmail) {this.recruiterCompanyEmail = recruiterCompanyEmail;}
    public String getRecruiterPhone() {
        return recruiterPhone;
    }
    public void setRecruiterPhone(String recruiterPhone) {
        this.recruiterPhone = recruiterPhone;
    }
    public String getCompanyWebsite() {return companyWebsite;}
    public void setCompanyWebsite(String companyWebsite) {this.companyWebsite = companyWebsite;}
    public String getCompanyLocation() {return companyLocation;}
    public void setCompanyLocation(String companyLocation) {this.companyLocation = companyLocation;}

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    private Long id;
    private Long userId;

    public String getRecruiterName() {
        return recruiterName;
    }

    public void setRecruiterName(String recruiterName) {
        this.recruiterName = recruiterName;
    }

    private String recruiterName;
    private String companyName;
    private String recruiterCompanyEmail;
    private String recruiterPhone;
    private String companyWebsite;
    private String companyLocation;



}
