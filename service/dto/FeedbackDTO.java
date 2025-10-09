package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Feedback} entity.
 */
public class FeedbackDTO extends AbstractAuditingDTO implements  Serializable {

    private Long id;

    @Size(max = 512)
    private String remarks;

    private Status status;

    private CategoryRefDTO category;

    private SectionDTO section;

    private MediaGrpDTO mediagrp;

    private UserDTO user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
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

    public SectionDTO getSection() {
        return section;
    }

    public void setSection(SectionDTO section) {
        this.section = section;
    }

    public MediaGrpDTO getMediagrp() {
        return mediagrp;
    }

    public void setMediagrp(MediaGrpDTO mediagrp) {
        this.mediagrp = mediagrp;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FeedbackDTO)) {
            return false;
        }

        FeedbackDTO feedbackDTO = (FeedbackDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, feedbackDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FeedbackDTO{" +
            "id=" + getId() +
            ", remarks='" + getRemarks() + "'" +
            ", status='" + getStatus() + "'" +
            ", category=" + getCategory() +
            ", section=" + getSection() +
            ", mediagrp=" + getMediagrp() +
            ", user=" + getUser() +
            "}";
    }
}
