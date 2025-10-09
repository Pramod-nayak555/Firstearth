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
 * Criteria class for the {@link com.blute.fearth.domain.UserTutorial} entity. This class is used
 * in {@link com.blute.fearth.web.rest.UserTutorialResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /user-tutorials?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class UserTutorialCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private InstantFilter tutorialStart;

    private LongFilter user;

    private LongFilter tutorial;

    private Boolean distinct;
    
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public UserTutorialCriteria() {}

    public UserTutorialCriteria(UserTutorialCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.tutorialStart = other.tutorialStart == null ? null : other.tutorialStart.copy();
        this.user = other.user == null ? null : other.user.copy();
        this.tutorial = other.tutorial == null ? null : other.tutorial.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public UserTutorialCriteria copy() {
        return new UserTutorialCriteria(this);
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

    public InstantFilter getTutorialStart() {
        return tutorialStart;
    }

    public InstantFilter tutorialStart() {
        if (tutorialStart == null) {
            tutorialStart = new InstantFilter();
        }
        return tutorialStart;
    }

    public void setTutorialStart(InstantFilter tutorialStart) {
        this.tutorialStart = tutorialStart;
    }

    public LongFilter getUser() {
        return user;
    }

    public LongFilter user() {
        if (user == null) {
            user = new LongFilter();
        }
        return user;
    }

    public void setUser(LongFilter user) {
        this.user = user;
    }

    public LongFilter getTutorial() {
        return tutorial;
    }

    public LongFilter tutorial() {
        if (tutorial == null) {
            tutorial = new LongFilter();
        }
        return tutorial;
    }

    public void setTutorial(LongFilter tutorial) {
        this.tutorial = tutorial;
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
        final UserTutorialCriteria that = (UserTutorialCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(tutorialStart, that.tutorialStart) &&
            Objects.equals(user, that.user) &&
            Objects.equals(tutorial, that.tutorial) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, tutorialStart, user, tutorial, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserTutorialCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (tutorialStart != null ? "tutorialStart=" + tutorialStart + ", " : "") +
            (user != null ? "user=" + user + ", " : "") +
            (tutorial != null ? "tutorial=" + tutorial + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
