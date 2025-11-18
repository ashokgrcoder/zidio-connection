package com.zidio_connection_Entity;

import com.zidio_connection_Enum.SubPlanDuration;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="sub_plan")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public SubPlanDuration getDuration() {
        return duration;
    }

    public void setDuration(SubPlanDuration duration) {
        this.duration = duration;
    }

    public String getFeautures() {
        return feautures;
    }

    public void setFeautures(String feautures) {
        this.feautures = feautures;
    }

    private String planName;
    private Double price;
    private String currency;
    private SubPlanDuration duration;
    private String feautures;

}
