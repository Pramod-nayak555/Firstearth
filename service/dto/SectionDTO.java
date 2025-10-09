package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Section} entity.
 */
public class SectionDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String sname;

    @NotNull
    @Size(max = 255)
    private String sdesc;

    private Integer sorder;

    private Integer sduration;

    private Integer sinterval;

    private Status status;

    private TutorialDTO tutorial;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getSdesc() {
        return sdesc;
    }

    public void setSdesc(String sdesc) {
        this.sdesc = sdesc;
    }

    public Integer getSorder() {
        return sorder;
    }

    public void setSorder(Integer sorder) {
        this.sorder = sorder;
    }

    public Integer getSduration() {
        return sduration;
    }

    public void setSduration(Integer sduration) {
        this.sduration = sduration;
    }

    public Integer getSinterval() {
        return sinterval;
    }

    public void setSinterval(Integer sinterval) {
        this.sinterval = sinterval;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public TutorialDTO getTutorial() {
        return tutorial;
    }

    public void setTutorial(TutorialDTO tutorial) {
        this.tutorial = tutorial;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SectionDTO)) {
            return false;
        }

        SectionDTO sectionDTO = (SectionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, sectionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SectionDTO{" +
            "id=" + getId() +
            ", sname='" + getSname() + "'" +
            ", sdesc='" + getSdesc() + "'" +
            ", sorder=" + getSorder() +
            ", sduration=" + getSduration() +
            ", sinterval=" + getSinterval() +
            ", status='" + getStatus() + "'" +
            ", tutorial=" + getTutorial() +
            "}";
    }
}
