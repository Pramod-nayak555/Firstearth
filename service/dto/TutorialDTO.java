package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Tutorial} entity.
 */
public class TutorialDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 90)
    private String tname;

    @NotNull
    @Size(max = 255)
    private String tdesc;

    private Status status;

    private CategoryRefDTO category;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTname() {
        return tname;
    }

    public void setTname(String tname) {
        this.tname = tname;
    }

    public String getTdesc() {
        return tdesc;
    }

    public void setTdesc(String tdesc) {
        this.tdesc = tdesc;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TutorialDTO)) {
            return false;
        }

        TutorialDTO tutorialDTO = (TutorialDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tutorialDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TutorialDTO{" +
            "id=" + getId() +
            ", tname='" + getTname() + "'" +
            ", tdesc='" + getTdesc() + "'" +
            ", status='" + getStatus() + "'" +
            ", category=" + getCategory() +
            "}";
    }
}
