package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Advertisement} entity.
 */
public class AdvertisementDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String advname;

    @NotNull
    @Size(max = 255)
    private String advdesc;

    private Status status;

    private CategoryRefDTO category;

    private MediaGrpDTO mediagrp;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAdvname() {
        return advname;
    }

    public void setAdvname(String advname) {
        this.advname = advname;
    }

    public String getAdvdesc() {
        return advdesc;
    }

    public void setAdvdesc(String advdesc) {
        this.advdesc = advdesc;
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

    public MediaGrpDTO getMediagrp() {
        return mediagrp;
    }

    public void setMediagrp(MediaGrpDTO mediagrp) {
        this.mediagrp = mediagrp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdvertisementDTO)) {
            return false;
        }

        AdvertisementDTO advertisementDTO = (AdvertisementDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, advertisementDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AdvertisementDTO{" +
            "id=" + getId() +
            ", advname='" + getAdvname() + "'" +
            ", advdesc='" + getAdvdesc() + "'" +
            ", status='" + getStatus() + "'" +
            ", category=" + getCategory() +
            ", mediagrp=" + getMediagrp() +
            "}";
    }
}
