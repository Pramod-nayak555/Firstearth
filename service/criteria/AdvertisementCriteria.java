package com.blute.fearth.service.criteria;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.filter.DoubleFilter;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.FloatFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

/**
 * Criteria class for the {@link com.blute.fearth.domain.Advertisement} entity. This class is used
 * in {@link com.blute.fearth.web.rest.AdvertisementResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /advertisements?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class AdvertisementCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Status
     */
    public static class StatusFilter extends Filter<Status> {

        public StatusFilter() {}

        public StatusFilter(StatusFilter filter) {
            super(filter);
        }

        @Override
        public StatusFilter copy() {
            return new StatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter advname;

    private StringFilter advdesc;

    private StatusFilter status;

    private LongFilter categoryId;

    private LongFilter mediagrpId;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;

    public AdvertisementCriteria() {}

    public AdvertisementCriteria(AdvertisementCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.advname = other.advname == null ? null : other.advname.copy();
        this.advdesc = other.advdesc == null ? null : other.advdesc.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.categoryId = other.categoryId == null ? null : other.categoryId.copy();
        this.mediagrpId = other.mediagrpId == null ? null : other.mediagrpId.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
    }

    @Override
    public AdvertisementCriteria copy() {
        return new AdvertisementCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }
    
    
    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            createdDate = new InstantFilter();
        }
        return createdDate;
    }
    
    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
        	createdBy = new StringFilter();
        }
        return createdBy;
    }

    

    public StringFilter getAdvname() {
        return advname;
    }

    public StringFilter advname() {
        if (advname == null) {
            advname = new StringFilter();
        }
        return advname;
    }

    public void setAdvname(StringFilter advname) {
        this.advname = advname;
    }

    public StringFilter getAdvdesc() {
        return advdesc;
    }

    public StringFilter advdesc() {
        if (advdesc == null) {
            advdesc = new StringFilter();
        }
        return advdesc;
    }

    public void setAdvdesc(StringFilter advdesc) {
        this.advdesc = advdesc;
    }

    public StatusFilter getStatus() {
        return status;
    }

    public StatusFilter status() {
        if (status == null) {
            status = new StatusFilter();
        }
        return status;
    }

    public void setStatus(StatusFilter status) {
        this.status = status;
    }

    public LongFilter getCategoryId() {
        return categoryId;
    }

    public LongFilter categoryId() {
        if (categoryId == null) {
            categoryId = new LongFilter();
        }
        return categoryId;
    }

    public void setCategoryId(LongFilter categoryId) {
        this.categoryId = categoryId;
    }

    public LongFilter getMediagrpId() {
        return mediagrpId;
    }

    public LongFilter mediagrpId() {
        if (mediagrpId == null) {
            mediagrpId = new LongFilter();
        }
        return mediagrpId;
    }

    public void setMediagrpId(LongFilter mediagrpId) {
        this.mediagrpId = mediagrpId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final AdvertisementCriteria that = (AdvertisementCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(advname, that.advname) &&
            Objects.equals(advdesc, that.advdesc) &&
            Objects.equals(status, that.status) &&
            Objects.equals(categoryId, that.categoryId) &&
            Objects.equals(mediagrpId, that.mediagrpId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, advname, advdesc, status, categoryId, mediagrpId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AdvertisementCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (advname != null ? "advname=" + advname + ", " : "") +
            (advdesc != null ? "advdesc=" + advdesc + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (categoryId != null ? "categoryId=" + categoryId + ", " : "") +
            (mediagrpId != null ? "mediagrpId=" + mediagrpId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
