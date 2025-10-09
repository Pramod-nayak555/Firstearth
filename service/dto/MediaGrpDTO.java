package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.MediaGrp} entity.
 */
public class MediaGrpDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String mmdesc;

    private Status status;

    private CategoryRefDTO category;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMmdesc() {
        return mmdesc;
    }

    public void setMmdesc(String mmdesc) {
        this.mmdesc = mmdesc;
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
        if (!(o instanceof MediaGrpDTO)) {
            return false;
        }

        MediaGrpDTO mediaGrpDTO = (MediaGrpDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mediaGrpDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MediaGrpDTO{" +
            "id=" + getId() +
            ", mmdesc='" + getMmdesc() + "'" +
            ", status='" + getStatus() + "'" +
            ", category=" + getCategory() +
            "}";
    }
}
