package com.blute.fearth.service.criteria;

import com.blute.fearth.domain.enumeration.DispatchStatus;
import java.io.Serializable;
import java.util.Objects;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.Filter;
import tech.jhipster.service.filter.FloatFilter;
import tech.jhipster.service.filter.InstantFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

/**
 * Criteria class for the {@link com.blute.fearth.domain.Dispatch} entity. This class is used
 * in {@link com.blute.fearth.web.rest.DispatchResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /dispatches?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class DispatchCriteria implements Serializable, Criteria {

    /**
     * Class for filtering DispatchStatus
     */
    public static class DispatchStatusFilter extends Filter<DispatchStatus> {

        public DispatchStatusFilter() {}

        public DispatchStatusFilter(DispatchStatusFilter filter) {
            super(filter);
        }

        @Override
        public DispatchStatusFilter copy() {
            return new DispatchStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private FloatFilter amount;

    private StringFilter remarks;

    private InstantFilter dispatchdate;

    private StringFilter dispatched;

    private DispatchStatusFilter status;

    private LongFilter userId;

    private LongFilter propertyId;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public DispatchCriteria() {}

    public DispatchCriteria(DispatchCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.amount = other.amount == null ? null : other.amount.copy();
        this.remarks = other.remarks == null ? null : other.remarks.copy();
        this.dispatchdate = other.dispatchdate == null ? null : other.dispatchdate.copy();
        this.dispatched = other.dispatched == null ? null : other.dispatched.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.userId = other.userId == null ? null : other.userId.copy();
        this.propertyId = other.propertyId == null ? null : other.propertyId.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public DispatchCriteria copy() {
        return new DispatchCriteria(this);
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

    

    public FloatFilter getAmount() {
        return amount;
    }

    public FloatFilter amount() {
        if (amount == null) {
            amount = new FloatFilter();
        }
        return amount;
    }

    public void setAmount(FloatFilter amount) {
        this.amount = amount;
    }

    public StringFilter getRemarks() {
        return remarks;
    }

    public StringFilter remarks() {
        if (remarks == null) {
            remarks = new StringFilter();
        }
        return remarks;
    }

    public void setRemarks(StringFilter remarks) {
        this.remarks = remarks;
    }

    public InstantFilter getDispatchdate() {
        return dispatchdate;
    }

    public InstantFilter dispatchdate() {
        if (dispatchdate == null) {
            dispatchdate = new InstantFilter();
        }
        return dispatchdate;
    }

    public void setDispatchdate(InstantFilter dispatchdate) {
        this.dispatchdate = dispatchdate;
    }

    public StringFilter getDispatched() {
        return dispatched;
    }

    public StringFilter dispatched() {
        if (dispatched == null) {
            dispatched = new StringFilter();
        }
        return dispatched;
    }

    public void setDispatched(StringFilter dispatched) {
        this.dispatched = dispatched;
    }

    public DispatchStatusFilter getStatus() {
        return status;
    }

    public DispatchStatusFilter status() {
        if (status == null) {
            status = new DispatchStatusFilter();
        }
        return status;
    }

    public void setStatus(DispatchStatusFilter status) {
        this.status = status;
    }

    public LongFilter getUserId() {
        return userId;
    }

    public LongFilter userId() {
        if (userId == null) {
            userId = new LongFilter();
        }
        return userId;
    }

    public void setUserId(LongFilter userId) {
        this.userId = userId;
    }

    public LongFilter getPropertyId() {
        return propertyId;
    }

    public LongFilter propertyId() {
        if (propertyId == null) {
            propertyId = new LongFilter();
        }
        return propertyId;
    }

    public void setPropertyId(LongFilter propertyId) {
        this.propertyId = propertyId;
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
        final DispatchCriteria that = (DispatchCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(amount, that.amount) &&
            Objects.equals(remarks, that.remarks) &&
            Objects.equals(dispatchdate, that.dispatchdate) &&
            Objects.equals(dispatched, that.dispatched) &&
            Objects.equals(status, that.status) &&
            Objects.equals(userId, that.userId) &&
            Objects.equals(propertyId, that.propertyId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, remarks, dispatchdate, dispatched, status, userId, propertyId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DispatchCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (amount != null ? "amount=" + amount + ", " : "") +
            (remarks != null ? "remarks=" + remarks + ", " : "") +
            (dispatchdate != null ? "dispatchdate=" + dispatchdate + ", " : "") +
            (dispatched != null ? "dispatched=" + dispatched + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (userId != null ? "userId=" + userId + ", " : "") +
            (propertyId != null ? "propertyId=" + propertyId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
