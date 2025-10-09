package com.blute.fearth.service.criteria;

import com.blute.fearth.domain.enumeration.EntityType;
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
 * Criteria class for the {@link com.blute.fearth.domain.CategoryRef} entity. This class is used
 * in {@link com.blute.fearth.web.rest.CategoryRefResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /category-refs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class CategoryRefCriteria implements Serializable, Criteria {

    /**
     * Class for filtering EntityType
     */
    public static class EntityTypeFilter extends Filter<EntityType> {

        public EntityTypeFilter() {}

        public EntityTypeFilter(EntityTypeFilter filter) {
            super(filter);
        }

        @Override
        public EntityTypeFilter copy() {
            return new EntityTypeFilter(this);
        }
    }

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

    private StringFilter cname;

    private EntityTypeFilter etype;

    private StringFilter type;

    private StatusFilter status;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;



    public CategoryRefCriteria() {}

    public CategoryRefCriteria(CategoryRefCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.cname = other.cname == null ? null : other.cname.copy();
        this.etype = other.etype == null ? null : other.etype.copy();
        this.type = other.type == null ? null : other.type.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
    }

    @Override
    public CategoryRefCriteria copy() {
        return new CategoryRefCriteria(this);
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


    public StringFilter getCname() {
        return cname;
    }

    public StringFilter cname() {
        if (cname == null) {
            cname = new StringFilter();
        }
        return cname;
    }

    public void setCname(StringFilter cname) {
        this.cname = cname;
    }

    public EntityTypeFilter getEtype() {
        return etype;
    }

    public EntityTypeFilter etype() {
        if (etype == null) {
            etype = new EntityTypeFilter();
        }
        return etype;
    }

    public void setEtype(EntityTypeFilter etype) {
        this.etype = etype;
    }

    public StringFilter getType() {
        return type;
    }

    public StringFilter type() {
        if (type == null) {
            type = new StringFilter();
        }
        return type;
    }

    public void setType(StringFilter type) {
        this.type = type;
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
        final CategoryRefCriteria that = (CategoryRefCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(cname, that.cname) &&
            Objects.equals(etype, that.etype) &&
            Objects.equals(type, that.type) &&
            Objects.equals(status, that.status) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cname, etype, type, status, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CategoryRefCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (cname != null ? "cname=" + cname + ", " : "") +
            (etype != null ? "etype=" + etype + ", " : "") +
            (type != null ? "type=" + type + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
