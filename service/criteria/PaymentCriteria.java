package com.blute.fearth.service.criteria;

import com.blute.fearth.domain.enumeration.PaymentStatus;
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
 * Criteria class for the {@link com.blute.fearth.domain.Payment} entity. This
 * class is used in {@link com.blute.fearth.web.rest.PaymentResource} to receive
 * all the possible filtering options from the Http GET request parameters. For
 * example the following could be a valid request:
 * {@code /payments?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific
 * {@link Filter} class are used, we need to use fix type specific filters.
 */
public class PaymentCriteria implements Serializable, Criteria {

	/**
	 * Class for filtering PaymentStatus
	 */
	public static class PaymentStatusFilter extends Filter<PaymentStatus> {

		public PaymentStatusFilter() {
		}

		public PaymentStatusFilter(PaymentStatusFilter filter) {
			super(filter);
		}

		@Override
		public PaymentStatusFilter copy() {
			return new PaymentStatusFilter(this);
		}
	}

	private static final long serialVersionUID = 1L;

	private LongFilter id;

	private StringFilter method;

	private FloatFilter amntPaid;

	private StringFilter transId;

	private StringFilter transRemarks;

	private PaymentStatusFilter status;

	private LongFilter dispatchId;

	private LongFilter userId;

	private Boolean distinct;
	
	private InstantFilter createdDate;

	private StringFilter createdBy;


	public PaymentCriteria() {
	}

	public PaymentCriteria(PaymentCriteria other) {
		this.id = other.id == null ? null : other.id.copy();
		this.method = other.method == null ? null : other.method.copy();
		this.amntPaid = other.amntPaid == null ? null : other.amntPaid.copy();
		this.transId = other.transId == null ? null : other.transId.copy();
		this.transRemarks = other.transRemarks == null ? null : other.transRemarks.copy();
		this.status = other.status == null ? null : other.status.copy();
		this.dispatchId = other.dispatchId == null ? null : other.dispatchId.copy();
		this.userId = other.userId == null ? null : other.userId.copy();
		this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
		this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
		this.distinct = other.distinct;
	}

	@Override
	public PaymentCriteria copy() {
		return new PaymentCriteria(this);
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

	public StringFilter getMethod() {
		return method;
	}

	public StringFilter method() {
		if (method == null) {
			method = new StringFilter();
		}
		return method;
	}

	public void setMethod(StringFilter method) {
		this.method = method;
	}

	public FloatFilter getAmntPaid() {
		return amntPaid;
	}

	public FloatFilter amntPaid() {
		if (amntPaid == null) {
			amntPaid = new FloatFilter();
		}
		return amntPaid;
	}

	public void setAmntPaid(FloatFilter amntPaid) {
		this.amntPaid = amntPaid;
	}

	public StringFilter getTransId() {
		return transId;
	}

	public StringFilter transId() {
		if (transId == null) {
			transId = new StringFilter();
		}
		return transId;
	}

	public void setTransId(StringFilter transId) {
		this.transId = transId;
	}

	public StringFilter getTransRemarks() {
		return transRemarks;
	}

	public StringFilter transRemarks() {
		if (transRemarks == null) {
			transRemarks = new StringFilter();
		}
		return transRemarks;
	}

	public void setTransRemarks(StringFilter transRemarks) {
		this.transRemarks = transRemarks;
	}

	public PaymentStatusFilter getStatus() {
		return status;
	}

	public PaymentStatusFilter status() {
		if (status == null) {
			status = new PaymentStatusFilter();
		}
		return status;
	}

	public void setStatus(PaymentStatusFilter status) {
		this.status = status;
	}

	public LongFilter getDispatchId() {
		return dispatchId;
	}

	public LongFilter dispatchId() {
		if (dispatchId == null) {
			dispatchId = new LongFilter();
		}
		return dispatchId;
	}

	public void setDispatchId(LongFilter dispatchId) {
		this.dispatchId = dispatchId;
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

	public StringFilter createdBy() {
		if (createdBy == null) {
			createdBy = new StringFilter();
		}
		return createdBy;
	}

	public StringFilter getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(StringFilter createdBy) {
		this.createdBy = createdBy;
	}

	public InstantFilter createdDate() {
		if (createdDate == null) {
			createdDate = new InstantFilter();
		}
		return createdDate;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final PaymentCriteria that = (PaymentCriteria) o;
		return (Objects.equals(id, that.id) && Objects.equals(method, that.method)
				&& Objects.equals(amntPaid, that.amntPaid) && Objects.equals(transId, that.transId)
				&& Objects.equals(transRemarks, that.transRemarks) && Objects.equals(status, that.status)
				&& Objects.equals(dispatchId, that.dispatchId) && Objects.equals(userId, that.userId)
				&& Objects.equals(distinct, that.distinct));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, method, amntPaid, transId, transRemarks, status, dispatchId, userId, distinct);
	}

	// prettier-ignore
	@Override
	public String toString() {
		return "PaymentCriteria{" + (id != null ? "id=" + id + ", " : "")
				+ (method != null ? "method=" + method + ", " : "")
				+ (amntPaid != null ? "amntPaid=" + amntPaid + ", " : "")
				+ (transId != null ? "transId=" + transId + ", " : "")
				+ (transRemarks != null ? "transRemarks=" + transRemarks + ", " : "")
				+ (status != null ? "status=" + status + ", " : "")
				+ (dispatchId != null ? "dispatchId=" + dispatchId + ", " : "")
				+ (userId != null ? "userId=" + userId + ", " : "")
				+ (distinct != null ? "distinct=" + distinct + ", " : "") + "}";
	}
}
