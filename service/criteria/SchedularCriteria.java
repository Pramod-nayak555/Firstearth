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
 * Criteria class for the {@link com.blute.fearth.domain.Schedular} entity. This
 * class is used in {@link com.blute.fearth.web.rest.SchedularResource} to
 * receive all the possible filtering options from the Http GET request
 * parameters. For example the following could be a valid request:
 * {@code /schedulars?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific
 * {@link Filter} class are used, we need to use fix type specific filters.
 */
public class SchedularCriteria implements Serializable, Criteria {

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

	private StringFilter jobname;

	private LongFilter refid;

	private StringFilter triggertime;

	private IntegerFilter triggerinterval;

	private StatusFilter status;

	private LongFilter categoryId;

	private LongFilter triggertypeId;

	private Boolean distinct;

	private InstantFilter createdDate;

	private StringFilter createdBy;

	public SchedularCriteria() {
	}

	public SchedularCriteria(SchedularCriteria other) {
		this.id = other.id == null ? null : other.id.copy();
		this.jobname = other.jobname == null ? null : other.jobname.copy();
		this.refid = other.refid == null ? null : other.refid.copy();
		this.triggertime = other.triggertime == null ? null : other.triggertime.copy();
		this.triggerinterval = other.triggerinterval == null ? null : other.triggerinterval.copy();
		this.status = other.status == null ? null : other.status.copy();
		this.categoryId = other.categoryId == null ? null : other.categoryId.copy();
		this.triggertypeId = other.triggertypeId == null ? null : other.triggertypeId.copy();
		this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
		this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
		this.distinct = other.distinct;
	}

	@Override
	public SchedularCriteria copy() {
		return new SchedularCriteria(this);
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

	public StringFilter getJobname() {
		return jobname;
	}

	public StringFilter jobname() {
		if (jobname == null) {
			jobname = new StringFilter();
		}
		return jobname;
	}

	public void setJobname(StringFilter jobname) {
		this.jobname = jobname;
	}

	public LongFilter getRefid() {
		return refid;
	}

	public LongFilter refid() {
		if (refid == null) {
			refid = new LongFilter();
		}
		return refid;
	}

	public void setRefid(LongFilter refid) {
		this.refid = refid;
	}

	public StringFilter getTriggertime() {
		return triggertime;
	}

	public StringFilter triggertime() {
		if (triggertime == null) {
			triggertime = new StringFilter();
		}
		return triggertime;
	}

	public void setTriggertime(StringFilter triggertime) {
		this.triggertime = triggertime;
	}

	public IntegerFilter getTriggerinterval() {
		return triggerinterval;
	}

	public IntegerFilter triggerinterval() {
		if (triggerinterval == null) {
			triggerinterval = new IntegerFilter();
		}
		return triggerinterval;
	}

	public void setTriggerinterval(IntegerFilter triggerinterval) {
		this.triggerinterval = triggerinterval;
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

	public LongFilter getTriggertypeId() {
		return triggertypeId;
	}

	public LongFilter triggertypeId() {
		if (triggertypeId == null) {
			triggertypeId = new LongFilter();
		}
		return triggertypeId;
	}

	public void setTriggertypeId(LongFilter triggertypeId) {
		this.triggertypeId = triggertypeId;
	}

	public Boolean getDistinct() {
		return distinct;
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
		final SchedularCriteria that = (SchedularCriteria) o;
		return (Objects.equals(id, that.id) && Objects.equals(jobname, that.jobname)
				&& Objects.equals(refid, that.refid) && Objects.equals(triggertime, that.triggertime)
				&& Objects.equals(triggerinterval, that.triggerinterval) && Objects.equals(status, that.status)
				&& Objects.equals(categoryId, that.categoryId) && Objects.equals(triggertypeId, that.triggertypeId)
				&& Objects.equals(distinct, that.distinct));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, jobname, refid, triggertime, triggerinterval, status, categoryId, triggertypeId,
				distinct);
	}

	// prettier-ignore
	@Override
	public String toString() {
		return "SchedularCriteria{" + (id != null ? "id=" + id + ", " : "")
				+ (jobname != null ? "jobname=" + jobname + ", " : "") + (refid != null ? "refid=" + refid + ", " : "")
				+ (triggertime != null ? "triggertime=" + triggertime + ", " : "")
				+ (triggerinterval != null ? "triggerinterval=" + triggerinterval + ", " : "")
				+ (status != null ? "status=" + status + ", " : "")
				+ (categoryId != null ? "categoryId=" + categoryId + ", " : "")
				+ (triggertypeId != null ? "triggertypeId=" + triggertypeId + ", " : "")
				+ (distinct != null ? "distinct=" + distinct + ", " : "") + "}";
	}
}
