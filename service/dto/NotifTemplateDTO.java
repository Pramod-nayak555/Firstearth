package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.NotificationStatus;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.NotifTemplate} entity.
 */
public class NotifTemplateDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String ntitle;

    @NotNull
    @Size(max = 255)
    private String ndesc;

    private NotificationStatus nstatus;

    private CategoryRefDTO category;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNtitle() {
        return ntitle;
    }

    public void setNtitle(String ntitle) {
        this.ntitle = ntitle;
    }

    public String getNdesc() {
        return ndesc;
    }

    public void setNdesc(String ndesc) {
        this.ndesc = ndesc;
    }

    public NotificationStatus getNstatus() {
        return nstatus;
    }

    public void setNstatus(NotificationStatus nstatus) {
        this.nstatus = nstatus;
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
        if (!(o instanceof NotifTemplateDTO)) {
            return false;
        }

        NotifTemplateDTO notifTemplateDTO = (NotifTemplateDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, notifTemplateDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotifTemplateDTO{" +
            "id=" + getId() +
            ", ntitle='" + getNtitle() + "'" +
            ", ndesc='" + getNdesc() + "'" +
            ", nstatus='" + getNstatus() + "'" +
            ", category=" + getCategory() +
            "}";
    }
}
