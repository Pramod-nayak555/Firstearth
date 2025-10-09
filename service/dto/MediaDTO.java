package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Lob;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Media} entity.
 */
public class MediaDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String mname;

    @NotNull
    @Size(max = 255)
    private String mdesc;

    @Size(max = 512)
    private String murl;

    @Lob
    private byte[] mlocal;

    private String mlocalContentType;
    private Integer morder;

    private Status status;

    private CategoryRefDTO category;

    private CategoryRefDTO storetype;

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

    public String getMurl() {
        return murl;
    }

    public void setMurl(String murl) {
        this.murl = murl;
    }

    public byte[] getMlocal() {
        return mlocal;
    }

    public void setMlocal(byte[] mlocal) {
        this.mlocal = mlocal;
    }

    public String getMlocalContentType() {
        return mlocalContentType;
    }

    public void setMlocalContentType(String mlocalContentType) {
        this.mlocalContentType = mlocalContentType;
    }

    public Integer getMorder() {
        return morder;
    }

    public void setMorder(Integer morder) {
        this.morder = morder;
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

    public CategoryRefDTO getStoretype() {
        return storetype;
    }

    public void setStoretype(CategoryRefDTO storetype) {
        this.storetype = storetype;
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
        if (!(o instanceof MediaDTO)) {
            return false;
        }

        MediaDTO mediaDTO = (MediaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mediaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MediaDTO{" +
            "id=" + getId() +
            ", mname='" + getMname() + "'" +
            ", mdesc='" + getMdesc() + "'" +
            ", murl='" + getMurl() + "'" +
            ", mlocal='" + getMlocal() + "'" +
            ", morder=" + getMorder() +
            ", status='" + getStatus() + "'" +
            ", category=" + getCategory() +
            ", storetype=" + getStoretype() +
            ", mediagrp=" + getMediagrp() +
            "}";
    }
}
