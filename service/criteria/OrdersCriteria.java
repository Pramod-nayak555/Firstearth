package com.blute.fearth.service.criteria;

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
 * Criteria class for the {@link com.blute.fearth.domain.Orders} entity. This
 * class is used in {@link com.blute.fearth.web.rest.OrdersResource} to receive
 * all the possible filtering options from the Http GET request parameters. For
 * example the following could be a valid request:
 * {@code /orders?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific
 * {@link Filter} class are used, we need to use fix type specific filters.
 */
public class OrdersCriteria implements Serializable, Criteria {

	private static final long serialVersionUID = 1L;

	private LongFilter id;

	private IntegerFilter qnty;

	private LongFilter userId;

	private LongFilter merchandizeId;

	private LongFilter discpatchId;

	private Boolean distinct;

	private InstantFilter createdDate;

	private StringFilter createdBy;

	public OrdersCriteria() {
	}

	public OrdersCriteria(OrdersCriteria other) {
		this.id = other.id == null ? null : other.id.copy();
		this.qnty = other.qnty == null ? null : other.qnty.copy();
		this.userId = other.userId == null ? null : other.userId.copy();
		this.merchandizeId = other.merchandizeId == null ? null : other.merchandizeId.copy();
		this.discpatchId = other.discpatchId == null ? null : other.discpatchId.copy();
		this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
		this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
		this.distinct = other.distinct;
	}

	@Override
	public OrdersCriteria copy() {
		return new OrdersCriteria(this);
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

	public IntegerFilter getQnty() {
		return qnty;
	}

	public IntegerFilter qnty() {
		if (qnty == null) {
			qnty = new IntegerFilter();
		}
		return qnty;
	}

	public void setQnty(IntegerFilter qnty) {
		this.qnty = qnty;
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

	public LongFilter getMerchandizeId() {
		return merchandizeId;
	}

	public LongFilter merchandizeId() {
		if (merchandizeId == null) {
			merchandizeId = new LongFilter();
		}
		return merchandizeId;
	}

	public void setMerchandizeId(LongFilter merchandizeId) {
		this.merchandizeId = merchandizeId;
	}

	public LongFilter getDiscpatchId() {
		return discpatchId;
	}

	public LongFilter discpatchId() {
		if (discpatchId == null) {
			discpatchId = new LongFilter();
		}
		return discpatchId;
	}

	public void setDiscpatchId(LongFilter discpatchId) {
		this.discpatchId = discpatchId;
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
		final OrdersCriteria that = (OrdersCriteria) o;
		return (Objects.equals(id, that.id) && Objects.equals(qnty, that.qnty) && Objects.equals(userId, that.userId)
				&& Objects.equals(merchandizeId, that.merchandizeId) && Objects.equals(discpatchId, that.discpatchId)
				&& Objects.equals(distinct, that.distinct));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, qnty, userId, merchandizeId, discpatchId, distinct);
	}

	// prettier-ignore
	@Override
	public String toString() {
		return "OrdersCriteria{" + (id != null ? "id=" + id + ", " : "") + (qnty != null ? "qnty=" + qnty + ", " : "")
				+ (userId != null ? "userId=" + userId + ", " : "")
				+ (merchandizeId != null ? "merchandizeId=" + merchandizeId + ", " : "")
				+ (discpatchId != null ? "discpatchId=" + discpatchId + ", " : "")
				+ (distinct != null ? "distinct=" + distinct + ", " : "") + "}";
	}
}
