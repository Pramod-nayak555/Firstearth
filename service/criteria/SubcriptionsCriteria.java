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
 * Criteria class for the {@link com.blute.fearth.domain.Subcriptions} entity. This class is used
 * in {@link com.blute.fearth.web.rest.SubcriptionsResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /subcriptions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class SubcriptionsCriteria implements Serializable, Criteria {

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

    private StringFilter subsname;

    private StringFilter subsdesc;

    private FloatFilter subsprice;

    private IntegerFilter subsperiod;

    private FloatFilter offer;

    private InstantFilter offerstart;

    private InstantFilter offerend;

    private StatusFilter status;

    private Boolean distinct;

    private InstantFilter createdDate;
    
    private StringFilter createdBy;

    public SubcriptionsCriteria() {}

    public SubcriptionsCriteria(SubcriptionsCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.subsname = other.subsname == null ? null : other.subsname.copy();
        this.subsdesc = other.subsdesc == null ? null : other.subsdesc.copy();
        this.subsprice = other.subsprice == null ? null : other.subsprice.copy();
        this.subsperiod = other.subsperiod == null ? null : other.subsperiod.copy();
        this.offer = other.offer == null ? null : other.offer.copy();
        this.offerstart = other.offerstart == null ? null : other.offerstart.copy();
        this.offerend = other.offerend == null ? null : other.offerend.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public SubcriptionsCriteria copy() {
        return new SubcriptionsCriteria(this);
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

    public StringFilter getSubsname() {
        return subsname;
    }

    public StringFilter subsname() {
        if (subsname == null) {
            subsname = new StringFilter();
        }
        return subsname;
    }

    public void setSubsname(StringFilter subsname) {
        this.subsname = subsname;
    }

    public StringFilter getSubsdesc() {
        return subsdesc;
    }

    public StringFilter subsdesc() {
        if (subsdesc == null) {
            subsdesc = new StringFilter();
        }
        return subsdesc;
    }

    public void setSubsdesc(StringFilter subsdesc) {
        this.subsdesc = subsdesc;
    }

    public FloatFilter getSubsprice() {
        return subsprice;
    }

    public FloatFilter subsprice() {
        if (subsprice == null) {
            subsprice = new FloatFilter();
        }
        return subsprice;
    }

    public void setSubsprice(FloatFilter subsprice) {
        this.subsprice = subsprice;
    }

    public IntegerFilter getSubsperiod() {
        return subsperiod;
    }

    public IntegerFilter subsperiod() {
        if (subsperiod == null) {
            subsperiod = new IntegerFilter();
        }
        return subsperiod;
    }

    public void setSubsperiod(IntegerFilter subsperiod) {
        this.subsperiod = subsperiod;
    }

    public FloatFilter getOffer() {
        return offer;
    }

    public FloatFilter offer() {
        if (offer == null) {
            offer = new FloatFilter();
        }
        return offer;
    }

    public void setOffer(FloatFilter offer) {
        this.offer = offer;
    }

    public InstantFilter getOfferstart() {
        return offerstart;
    }

    public InstantFilter offerstart() {
        if (offerstart == null) {
            offerstart = new InstantFilter();
        }
        return offerstart;
    }

    public void setOfferstart(InstantFilter offerstart) {
        this.offerstart = offerstart;
    }

    public InstantFilter getOfferend() {
        return offerend;
    }

    public InstantFilter offerend() {
        if (offerend == null) {
            offerend = new InstantFilter();
        }
        return offerend;
    }

    public void setOfferend(InstantFilter offerend) {
        this.offerend = offerend;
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
        final SubcriptionsCriteria that = (SubcriptionsCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(subsname, that.subsname) &&
            Objects.equals(subsdesc, that.subsdesc) &&
            Objects.equals(subsprice, that.subsprice) &&
            Objects.equals(subsperiod, that.subsperiod) &&
            Objects.equals(offer, that.offer) &&
            Objects.equals(offerstart, that.offerstart) &&
            Objects.equals(offerend, that.offerend) &&
            Objects.equals(status, that.status) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, subsname, subsdesc, subsprice, subsperiod, offer, offerstart, offerend, status, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SubcriptionsCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (subsname != null ? "subsname=" + subsname + ", " : "") +
            (subsdesc != null ? "subsdesc=" + subsdesc + ", " : "") +
            (subsprice != null ? "subsprice=" + subsprice + ", " : "") +
            (subsperiod != null ? "subsperiod=" + subsperiod + ", " : "") +
            (offer != null ? "offer=" + offer + ", " : "") +
            (offerstart != null ? "offerstart=" + offerstart + ", " : "") +
            (offerend != null ? "offerend=" + offerend + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
