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
 * Criteria class for the {@link com.blute.fearth.domain.Chapter} entity. This class is used
 * in {@link com.blute.fearth.web.rest.ChapterResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /chapters?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class ChapterCriteria implements Serializable, Criteria {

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

    private StringFilter cdesc;

    private IntegerFilter corder;

    private IntegerFilter views;

    private IntegerFilter likes;

    private StatusFilter status;

    private LongFilter mediaId;

    private LongFilter sectionId;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public ChapterCriteria() {}

    public ChapterCriteria(ChapterCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.cname = other.cname == null ? null : other.cname.copy();
        this.cdesc = other.cdesc == null ? null : other.cdesc.copy();
        this.corder = other.corder == null ? null : other.corder.copy();
        this.views = other.views == null ? null : other.views.copy();
        this.likes = other.likes == null ? null : other.likes.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.mediaId = other.mediaId == null ? null : other.mediaId.copy();
        this.sectionId = other.sectionId == null ? null : other.sectionId.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public ChapterCriteria copy() {
        return new ChapterCriteria(this);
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

    public StringFilter getCdesc() {
        return cdesc;
    }

    public StringFilter cdesc() {
        if (cdesc == null) {
            cdesc = new StringFilter();
        }
        return cdesc;
    }

    public void setCdesc(StringFilter cdesc) {
        this.cdesc = cdesc;
    }

    public IntegerFilter getCorder() {
        return corder;
    }

    public IntegerFilter corder() {
        if (corder == null) {
            corder = new IntegerFilter();
        }
        return corder;
    }

    public void setCorder(IntegerFilter corder) {
        this.corder = corder;
    }

    public IntegerFilter getViews() {
        return views;
    }

    public IntegerFilter views() {
        if (views == null) {
            views = new IntegerFilter();
        }
        return views;
    }

    public void setViews(IntegerFilter views) {
        this.views = views;
    }

    public IntegerFilter getLikes() {
        return likes;
    }

    public IntegerFilter likes() {
        if (likes == null) {
            likes = new IntegerFilter();
        }
        return likes;
    }

    public void setLikes(IntegerFilter likes) {
        this.likes = likes;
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

    public LongFilter getMediaId() {
        return mediaId;
    }

    public LongFilter mediaId() {
        if (mediaId == null) {
            mediaId = new LongFilter();
        }
        return mediaId;
    }

    public void setMediaId(LongFilter mediaId) {
        this.mediaId = mediaId;
    }

    public LongFilter getSectionId() {
        return sectionId;
    }

    public LongFilter sectionId() {
        if (sectionId == null) {
            sectionId = new LongFilter();
        }
        return sectionId;
    }

    public void setSectionId(LongFilter sectionId) {
        this.sectionId = sectionId;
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
        final ChapterCriteria that = (ChapterCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(cname, that.cname) &&
            Objects.equals(cdesc, that.cdesc) &&
            Objects.equals(corder, that.corder) &&
            Objects.equals(views, that.views) &&
            Objects.equals(likes, that.likes) &&
            Objects.equals(status, that.status) &&
            Objects.equals(mediaId, that.mediaId) &&
            Objects.equals(sectionId, that.sectionId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cname, cdesc, corder, views, likes, status, mediaId, sectionId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ChapterCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (cname != null ? "cname=" + cname + ", " : "") +
            (cdesc != null ? "cdesc=" + cdesc + ", " : "") +
            (corder != null ? "corder=" + corder + ", " : "") +
            (views != null ? "views=" + views + ", " : "") +
            (likes != null ? "likes=" + likes + ", " : "") +
            (status != null ? "status=" + status + ", " : "") +
            (mediaId != null ? "mediaId=" + mediaId + ", " : "") +
            (sectionId != null ? "sectionId=" + sectionId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
