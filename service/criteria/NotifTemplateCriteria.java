package com.blute.fearth.service.criteria;

import com.blute.fearth.domain.enumeration.NotificationStatus;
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
 * Criteria class for the {@link com.blute.fearth.domain.NotifTemplate} entity.
 * This class is used in {@link com.blute.fearth.web.rest.NotifTemplateResource}
 * to receive all the possible filtering options from the Http GET request
 * parameters. For example the following could be a valid request:
 * {@code /notif-templates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific
 * {@link Filter} class are used, we need to use fix type specific filters.
 */
public class NotifTemplateCriteria implements Serializable, Criteria {

	/**
	 * Class for filtering NotificationStatus
	 */
	public static class NotificationStatusFilter extends Filter<NotificationStatus> {

		public NotificationStatusFilter() {
		}

		public NotificationStatusFilter(NotificationStatusFilter filter) {
			super(filter);
		}

		@Override
		public NotificationStatusFilter copy() {
			return new NotificationStatusFilter(this);
		}
	}

	private static final long serialVersionUID = 1L;

	private LongFilter id;

	private StringFilter ntitle;

	private StringFilter ndesc;

	private NotificationStatusFilter nstatus;

	private LongFilter categoryId;

	private Boolean distinct;
	
	private InstantFilter createdDate;

	private StringFilter createdBy;

	public NotifTemplateCriteria() {
	}

	public NotifTemplateCriteria(NotifTemplateCriteria other) {
		this.id = other.id == null ? null : other.id.copy();
		this.ntitle = other.ntitle == null ? null : other.ntitle.copy();
		this.ndesc = other.ndesc == null ? null : other.ndesc.copy();
		this.nstatus = other.nstatus == null ? null : other.nstatus.copy();
		this.categoryId = other.categoryId == null ? null : other.categoryId.copy();
		this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
		this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
		this.distinct = other.distinct;
	}

	@Override
	public NotifTemplateCriteria copy() {
		return new NotifTemplateCriteria(this);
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

	public StringFilter getNtitle() {
		return ntitle;
	}

	public StringFilter ntitle() {
		if (ntitle == null) {
			ntitle = new StringFilter();
		}
		return ntitle;
	}

	public void setNtitle(StringFilter ntitle) {
		this.ntitle = ntitle;
	}

	public StringFilter getNdesc() {
		return ndesc;
	}

	public StringFilter ndesc() {
		if (ndesc == null) {
			ndesc = new StringFilter();
		}
		return ndesc;
	}

	public void setNdesc(StringFilter ndesc) {
		this.ndesc = ndesc;
	}

	public NotificationStatusFilter getNstatus() {
		return nstatus;
	}

	public NotificationStatusFilter nstatus() {
		if (nstatus == null) {
			nstatus = new NotificationStatusFilter();
		}
		return nstatus;
	}

	public void setNstatus(NotificationStatusFilter nstatus) {
		this.nstatus = nstatus;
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
		final NotifTemplateCriteria that = (NotifTemplateCriteria) o;
		return (Objects.equals(id, that.id) && Objects.equals(ntitle, that.ntitle) && Objects.equals(ndesc, that.ndesc)
				&& Objects.equals(nstatus, that.nstatus) && Objects.equals(categoryId, that.categoryId)
				&& Objects.equals(distinct, that.distinct));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, ntitle, ndesc, nstatus, categoryId, distinct);
	}

	// prettier-ignore
	@Override
	public String toString() {
		return "NotifTemplateCriteria{" + (id != null ? "id=" + id + ", " : "")
				+ (ntitle != null ? "ntitle=" + ntitle + ", " : "") + (ndesc != null ? "ndesc=" + ndesc + ", " : "")
				+ (nstatus != null ? "nstatus=" + nstatus + ", " : "")
				+ (categoryId != null ? "categoryId=" + categoryId + ", " : "")
				+ (distinct != null ? "distinct=" + distinct + ", " : "") + "}";
	}
}
