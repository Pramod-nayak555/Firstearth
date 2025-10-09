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
 * Criteria class for the {@link com.blute.fearth.domain.UserSchedular} entity. This class is used
 * in {@link com.blute.fearth.web.rest.UserSchedularResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /user-schedulars?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class UserSchedularCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LongFilter user;

    private LongFilter schedule;

    private LongFilter notification;

    private Boolean distinct;
    
    private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public UserSchedularCriteria() {}

    public UserSchedularCriteria(UserSchedularCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.user = other.user == null ? null : other.user.copy();
        this.schedule = other.schedule == null ? null : other.schedule.copy();
        this.notification = other.notification == null ? null : other.notification.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public UserSchedularCriteria copy() {
        return new UserSchedularCriteria(this);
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

    public LongFilter getSchedule() {
        return schedule;
    }

    public LongFilter schedule() {
        if (schedule == null) {
            schedule = new LongFilter();
        }
        return schedule;
    }

    public void setSchedule(LongFilter schedule) {
        this.schedule = schedule;
    }

    public LongFilter getNotification() {
        return notification;
    }

    public LongFilter notification() {
        if (notification == null) {
            notification = new LongFilter();
        }
        return notification;
    }

    public void setNotification(LongFilter notification) {
        this.notification = notification;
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
        final UserSchedularCriteria that = (UserSchedularCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(user, that.user) &&
            Objects.equals(schedule, that.schedule) &&
            Objects.equals(notification, that.notification) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, user, schedule, notification, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserSchedularCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (user != null ? "user=" + user + ", " : "") +
            (schedule != null ? "schedule=" + schedule + ", " : "") +
            (notification != null ? "notification=" + notification + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
