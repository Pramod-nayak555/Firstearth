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
 * Criteria class for the {@link com.blute.fearth.domain.Merchandize} entity.
 * This class is used in {@link com.blute.fearth.web.rest.MerchandizeResource}
 * to receive all the possible filtering options from the Http GET request
 * parameters. For example the following could be a valid request:
 * {@code /merchandizes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific
 * {@link Filter} class are used, we need to use fix type specific filters.
 */
public class MerchandizeCriteria implements Serializable, Criteria {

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

	private StringFilter mname;

	private StringFilter mdesc;

	private FloatFilter mprice;

	private FloatFilter moffer;

	private StatusFilter status;

	private LongFilter mediagrpId;

	private Boolean distinct;

	private InstantFilter createdDate;

	private StringFilter createdBy;

	public MerchandizeCriteria() {
	}

	public MerchandizeCriteria(MerchandizeCriteria other) {
		this.id = other.id == null ? null : other.id.copy();
		this.mname = other.mname == null ? null : other.mname.copy();
		this.mdesc = other.mdesc == null ? null : other.mdesc.copy();
		this.mprice = other.mprice == null ? null : other.mprice.copy();
		this.moffer = other.moffer == null ? null : other.moffer.copy();
		this.status = other.status == null ? null : other.status.copy();
		this.mediagrpId = other.mediagrpId == null ? null : other.mediagrpId.copy();
		this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
		this.createdBy = other.createdBy == null ? null : other.createdBy.copy();
		this.distinct = other.distinct;
	}

	@Override
	public MerchandizeCriteria copy() {
		return new MerchandizeCriteria(this);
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

	public FloatFilter getMprice() {
		return mprice;
	}

	public FloatFilter mprice() {
		if (mprice == null) {
			mprice = new FloatFilter();
		}
		return mprice;
	}

	public void setMprice(FloatFilter mprice) {
		this.mprice = mprice;
	}

	public FloatFilter getMoffer() {
		return moffer;
	}

	public FloatFilter moffer() {
		if (moffer == null) {
			moffer = new FloatFilter();
		}
		return moffer;
	}

	public void setMoffer(FloatFilter moffer) {
		this.moffer = moffer;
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
		final MerchandizeCriteria that = (MerchandizeCriteria) o;
		return (Objects.equals(id, that.id) && Objects.equals(mname, that.mname) && Objects.equals(mdesc, that.mdesc)
				&& Objects.equals(mprice, that.mprice) && Objects.equals(moffer, that.moffer)
				&& Objects.equals(status, that.status) && Objects.equals(mediagrpId, that.mediagrpId)
				&& Objects.equals(distinct, that.distinct));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, mname, mdesc, mprice, moffer, status, mediagrpId, distinct);
	}

	// prettier-ignore
	@Override
	public String toString() {
		return "MerchandizeCriteria{" + (id != null ? "id=" + id + ", " : "")
				+ (mname != null ? "mname=" + mname + ", " : "") + (mdesc != null ? "mdesc=" + mdesc + ", " : "")
				+ (mprice != null ? "mprice=" + mprice + ", " : "") + (moffer != null ? "moffer=" + moffer + ", " : "")
				+ (status != null ? "status=" + status + ", " : "")
				+ (mediagrpId != null ? "mediagrpId=" + mediagrpId + ", " : "")
				+ (distinct != null ? "distinct=" + distinct + ", " : "") + "}";
	}
}
