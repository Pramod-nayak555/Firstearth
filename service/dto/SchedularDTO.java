package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Schedular} entity.
 */
public class SchedularDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String jobname;

    @NotNull
    private Long refid;

    @Size(max = 255)
    private String triggertime;

    private Integer triggerinterval;

    private Status status;

    private CategoryRefDTO category;

    private CategoryRefDTO triggertype;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobname() {
        return jobname;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }

    public Long getRefid() {
        return refid;
    }

    public void setRefid(Long refid) {
        this.refid = refid;
    }

    public String getTriggertime() {
        return triggertime;
    }

    public void setTriggertime(String triggertime) {
        this.triggertime = triggertime;
    }

    public Integer getTriggerinterval() {
        return triggerinterval;
    }

    public void setTriggerinterval(Integer triggerinterval) {
        this.triggerinterval = triggerinterval;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public CategoryRefDTO getCategory() {
        return category;
    }

    public void setCategory(CategoryRefDTO category) {
        this.category = category;
    }

    public CategoryRefDTO getTriggertype() {
        return triggertype;
    }

    public void setTriggertype(CategoryRefDTO triggertype) {
        this.triggertype = triggertype;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SchedularDTO)) {
            return false;
        }

        SchedularDTO schedularDTO = (SchedularDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, schedularDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SchedularDTO{" +
            "id=" + getId() +
            ", jobname='" + getJobname() + "'" +
            ", refid=" + getRefid() +
            ", triggertime='" + getTriggertime() + "'" +
            ", triggerinterval=" + getTriggerinterval() +
            ", status='" + getStatus() + "'" +
            ", category=" + getCategory() +
            ", triggertype=" + getTriggertype() +
            "}";
    }
}
