package com.blute.fearth.service.criteria;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

/**
 * Criteria class for the {@link com.blute.fearth.domain.Section} entity. This class is used
 * in {@link com.blute.fearth.web.rest.SectionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /sections?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class SectionCriteria implements Serializable, Criteria {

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

    private StringFilter sname;

    private StringFilter sdesc;

    private IntegerFilter sorder;

    private IntegerFilter sduration;

    private IntegerFilter sinterval;

    private StatusFilter status;

    private LongFilter tutorialId;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public SectionCriteria() {}

    public SectionCriteria(SectionCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.sname = other.sname == null ? null : other.sname.copy();
        this.sdesc = other.sdesc == null ? null : other.sdesc.copy();
        this.sorder = other.sorder == null ? null : other.sorder.copy();
        this.sduration = other.sduration == null ? null : other.sduration.copy();
        this.sinterval = other.sinterval == null ? null : other.sinterval.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.tutorialId = other.tutorialId == null ? null : other.tutorialId.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public SectionCriteria copy() {
        return new SectionCriteria(this);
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

    public StringFilter getSname() {
        return sname;
    }

    public StringFilter sname() {
        if (sname == null) {
            sname = new StringFilter();
        }
        return sname;
    }

    public void setSname(StringFilter sname) {
        this.sname = sname;
    }

    public StringFilter getSdesc() {
        return sdesc;
    }

    public StringFilter sdesc() {
        if (sdesc == null) {
            sdesc = new StringFilter();
        }
        return sdesc;
    }

    public void setSdesc(StringFilter sdesc) {
        this.sdesc = sdesc;
    }

    public IntegerFilter getSorder() {
        return sorder;
    }

    public IntegerFilter sorder() {
        if (sorder == null) {
            sorder = new IntegerFilter();
        }
        return sorder;
    }

    public void setSorder(IntegerFilter sorder) {
        this.sorder = sorder;
    }

    public IntegerFilter getSduration() {
        return sduration;
    }

    public IntegerFilter sduration() {
        if (sduration == null) {
            sduration = new IntegerFilter();
        }
        return sduration;
    }

    public void setSduration(IntegerFilter sduration) {
        this.sduration = sduration;
    }

    public IntegerFilter getSinterval() {
        return sinterval;
    }

    public IntegerFilter sinterval() {
        if (sinterval == null) {
            sinterval = new IntegerFilter();
        }
        return sinterval;
    }

    public void setSinterval(IntegerFilter sinterval) {
        this.sinterval = sinterval;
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

    public LongFilter getTutorialId() {
        return tutorialId;
    }

    public LongFilter tutorialId() {
        if (tutorialId == null) {
            tutorialId = new LongFilter();
        }
        return tutorialId;
    }

    public void setTutorialId(LongFilter tutorialId) {
        this.tutorialId = tutorialId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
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


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final SectionCriteria that = (SectionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(sname, that.sname) &&
            Objects.equals(sdesc, that.sdesc) &&
            Objects.equals(sorder, that.sorder) &&
            Objects.equals(sduration, that.sduration) &&
            Objects.equals(sinterval, that.sinterval) &&
            Objects.equals(status, that.status) &&
            Objects.equals(tutorialId, that.tutorialId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sname, sdesc, sorder, sduration, sinterval, status, tutorialId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SectionCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (sname != null ? "sname=" + sname + ", " : "") +
            (sdesc != null ? "sdesc=" + sdesc + ", " : "") +
            (sorder != null ? "sorder=" + sorder + ", " : "") +
            (sduration != null ? "sduration=" + sduration + ", " : "") +
            (sinterval != null ? "sinterval=" + sinterval + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (tutorialId != null ? "tutorialId=" + tutorialId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }

	
}
