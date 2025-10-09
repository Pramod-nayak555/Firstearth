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
 * Criteria class for the {@link com.blute.fearth.domain.Tutorial} entity. This class is used
 * in {@link com.blute.fearth.web.rest.TutorialResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /tutorials?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class TutorialCriteria implements Serializable, Criteria {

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

    private StringFilter tname;

    private StringFilter tdesc;

    private StatusFilter status;

    private LongFilter categoryId;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public TutorialCriteria() {}

    public TutorialCriteria(TutorialCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.tname = other.tname == null ? null : other.tname.copy();
        this.tdesc = other.tdesc == null ? null : other.tdesc.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.categoryId = other.categoryId == null ? null : other.categoryId.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public TutorialCriteria copy() {
        return new TutorialCriteria(this);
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

    public StringFilter getTname() {
        return tname;
    }

    public StringFilter tname() {
        if (tname == null) {
            tname = new StringFilter();
        }
        return tname;
    }

    public void setTname(StringFilter tname) {
        this.tname = tname;
    }

    public StringFilter getTdesc() {
        return tdesc;
    }

    public StringFilter tdesc() {
        if (tdesc == null) {
            tdesc = new StringFilter();
        }
        return tdesc;
    }

    public void setTdesc(StringFilter tdesc) {
        this.tdesc = tdesc;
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
        final TutorialCriteria that = (TutorialCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(tname, that.tname) &&
            Objects.equals(tdesc, that.tdesc) &&
            Objects.equals(status, that.status) &&
            Objects.equals(categoryId, that.categoryId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, tname, tdesc, status, categoryId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TutorialCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (tname != null ? "tname=" + tname + ", " : "") +
            (tdesc != null ? "tdesc=" + tdesc + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (categoryId != null ? "categoryId=" + categoryId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
