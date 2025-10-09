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
 * Criteria class for the {@link com.blute.fearth.domain.Media} entity. This class is used
 * in {@link com.blute.fearth.web.rest.MediaResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /media?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class MediaCriteria implements Serializable, Criteria {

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

    private StringFilter mname;

    private StringFilter mdesc;

    private StringFilter murl;

    private IntegerFilter morder;

    private StatusFilter status;

    private LongFilter categoryId;

    private LongFilter storetypeId;

    private LongFilter mediagrpId;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public MediaCriteria() {}

    public MediaCriteria(MediaCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.mname = other.mname == null ? null : other.mname.copy();
        this.mdesc = other.mdesc == null ? null : other.mdesc.copy();
        this.murl = other.murl == null ? null : other.murl.copy();
        this.morder = other.morder == null ? null : other.morder.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.categoryId = other.categoryId == null ? null : other.categoryId.copy();
        this.storetypeId = other.storetypeId == null ? null : other.storetypeId.copy();
        this.mediagrpId = other.mediagrpId == null ? null : other.mediagrpId.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public MediaCriteria copy() {
        return new MediaCriteria(this);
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


    public StringFilter getMname() {
        return mname;
    }

    public StringFilter mname() {
        if (mname == null) {
            mname = new StringFilter();
        }
        return mname;
    }

    public void setMname(StringFilter mname) {
        this.mname = mname;
    }

    public StringFilter getMdesc() {
        return mdesc;
    }

    public StringFilter mdesc() {
        if (mdesc == null) {
            mdesc = new StringFilter();
        }
        return mdesc;
    }

    public void setMdesc(StringFilter mdesc) {
        this.mdesc = mdesc;
    }

    public StringFilter getMurl() {
        return murl;
    }

    public StringFilter murl() {
        if (murl == null) {
            murl = new StringFilter();
        }
        return murl;
    }

    public void setMurl(StringFilter murl) {
        this.murl = murl;
    }

    public IntegerFilter getMorder() {
        return morder;
    }

    public IntegerFilter morder() {
        if (morder == null) {
            morder = new IntegerFilter();
        }
        return morder;
    }

    public void setMorder(IntegerFilter morder) {
        this.morder = morder;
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

    public LongFilter getStoretypeId() {
        return storetypeId;
    }

    public LongFilter storetypeId() {
        if (storetypeId == null) {
            storetypeId = new LongFilter();
        }
        return storetypeId;
    }

    public void setStoretypeId(LongFilter storetypeId) {
        this.storetypeId = storetypeId;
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
        final MediaCriteria that = (MediaCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(mname, that.mname) &&
            Objects.equals(mdesc, that.mdesc) &&
            Objects.equals(murl, that.murl) &&
            Objects.equals(morder, that.morder) &&
            Objects.equals(status, that.status) &&
            Objects.equals(categoryId, that.categoryId) &&
            Objects.equals(storetypeId, that.storetypeId) &&
            Objects.equals(mediagrpId, that.mediagrpId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, mname, mdesc, murl, morder, status, categoryId, storetypeId, mediagrpId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MediaCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (mname != null ? "mname=" + mname + ", " : "") +
            (mdesc != null ? "mdesc=" + mdesc + ", " : "") +
            (murl != null ? "murl=" + murl + ", " : "") +
            (morder != null ? "morder=" + morder + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (categoryId != null ? "categoryId=" + categoryId + ", " : "") +
            (storetypeId != null ? "storetypeId=" + storetypeId + ", " : "") +
            (mediagrpId != null ? "mediagrpId=" + mediagrpId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
