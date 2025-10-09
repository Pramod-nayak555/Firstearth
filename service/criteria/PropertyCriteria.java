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
 * Criteria class for the {@link com.blute.fearth.domain.Property} entity. This
 * class is used in {@link com.blute.fearth.web.rest.PropertyResource} to
 * receive all the possible filtering options from the Http GET request
 * parameters. For example the following could be a valid request:
 * {@code /properties?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific
 * {@link Filter} class are used, we need to use fix type specific filters.
 */
public class PropertyCriteria implements Serializable, Criteria {

	/**
	 * Class for filtering Status
	 */
	public static class StatusFilter extends Filter<Status> {

		public StatusFilter() {
		}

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

	private StringFilter address;

	private StringFilter addressmore;

	private FloatFilter lat;

	private FloatFilter lang;

	private StatusFilter status;

	private LongFilter userId;

	private LongFilter categoryId;

	private Boolean distinct;

	private InstantFilter createdDate;

	private StringFilter createdBy;

	public PropertyCriteria() {
	}

	public PropertyCriteria(PropertyCriteria other) {
		this.id = other.id == null ? null : other.id.copy();
		this.address = other.address == null ? null : other.address.copy();
		this.addressmore = other.addressmore == null ? null : other.addressmore.copy();
		this.lat = other.lat == null ? null : other.lat.copy();
		this.lang = other.lang == null ? null : other.lang.copy();
		this.status = other.status == null ? null : other.status.copy();
		this.userId = other.userId == null ? null : other.userId.copy();
		this.categoryId = other.categoryId == null ? null : other.categoryId.copy();
		this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
		this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
		this.distinct = other.distinct;
	}

	@Override
	public PropertyCriteria copy() {
		return new PropertyCriteria(this);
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

	public StringFilter getAddress() {
		return address;
	}

	public StringFilter address() {
		if (address == null) {
			address = new StringFilter();
		}
		return address;
	}

	public void setAddress(StringFilter address) {
		this.address = address;
	}

	public StringFilter getAddressmore() {
		return addressmore;
	}

	public StringFilter addressmore() {
		if (addressmore == null) {
			addressmore = new StringFilter();
		}
		return addressmore;
	}

	public void setAddressmore(StringFilter addressmore) {
		this.addressmore = addressmore;
	}

	public FloatFilter getLat() {
		return lat;
	}

	public FloatFilter lat() {
		if (lat == null) {
			lat = new FloatFilter();
		}
		return lat;
	}

	public void setLat(FloatFilter lat) {
		this.lat = lat;
	}

	public FloatFilter getLang() {
		return lang;
	}

	public FloatFilter lang() {
		if (lang == null) {
			lang = new FloatFilter();
		}
		return lang;
	}

	public void setLang(FloatFilter lang) {
		this.lang = lang;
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
		final PropertyCriteria that = (PropertyCriteria) o;
		return (Objects.equals(id, that.id) && Objects.equals(address, that.address)
				&& Objects.equals(addressmore, that.addressmore) && Objects.equals(lat, that.lat)
				&& Objects.equals(lang, that.lang) && Objects.equals(status, that.status)
				&& Objects.equals(userId, that.userId) && Objects.equals(categoryId, that.categoryId)
				&& Objects.equals(distinct, that.distinct));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, address, addressmore, lat, lang, status, userId, categoryId, distinct);
	}

	// prettier-ignore
	@Override
	public String toString() {
		return "PropertyCriteria{" + (id != null ? "id=" + id + ", " : "")
				+ (address != null ? "address=" + address + ", " : "")
				+ (addressmore != null ? "addressmore=" + addressmore + ", " : "")
				+ (lat != null ? "lat=" + lat + ", " : "") + (lang != null ? "lang=" + lang + ", " : "")
				+ (status != null ? "status=" + status + ", " : "") + (userId != null ? "userId=" + userId + ", " : "")
				+ (categoryId != null ? "categoryId=" + categoryId + ", " : "")
				+ (distinct != null ? "distinct=" + distinct + ", " : "") + "}";
	}
}
