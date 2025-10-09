package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Merchandize} entity.
 */
public class MerchandizeDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String mname;

    @NotNull
    @Size(max = 255)
    private String mdesc;

    @NotNull
    private Float mprice;

    private Float moffer;

    private Status status;

    private MediaGrpDTO mediagrp;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMname() {
        return mname;
    }

    public void setMname(String mname) {
        this.mname = mname;
    }

    public String getMdesc() {
        return mdesc;
    }

    public void setMdesc(String mdesc) {
        this.mdesc = mdesc;
    }

    public Float getMprice() {
        return mprice;
    }

    public void setMprice(Float mprice) {
        this.mprice = mprice;
    }

    public Float getMoffer() {
        return moffer;
    }

    public void setMoffer(Float moffer) {
        this.moffer = moffer;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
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
        if (!(o instanceof MerchandizeDTO)) {
            return false;
        }

        MerchandizeDTO merchandizeDTO = (MerchandizeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, merchandizeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MerchandizeDTO{" +
            "id=" + getId() +
            ", mname='" + getMname() + "'" +
            ", mdesc='" + getMdesc() + "'" +
            ", mprice=" + getMprice() +
            ", moffer=" + getMoffer() +
            ", status='" + getStatus() + "'" +
            ", mediagrp=" + getMediagrp() +
            "}";
    }
}
