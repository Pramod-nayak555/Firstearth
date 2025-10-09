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
 * Criteria class for the {@link com.blute.fearth.domain.UserSubscription} entity. This class is used
 * in {@link com.blute.fearth.web.rest.UserSubscriptionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /user-subscriptions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
public class UserSubscriptionCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private InstantFilter validUntil;

    private LongFilter user;

    private LongFilter subscription;

    private Boolean distinct;
    
   private InstantFilter createdDate;
    
    private StringFilter createdBy;


    public UserSubscriptionCriteria() {}

    public UserSubscriptionCriteria(UserSubscriptionCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.validUntil = other.validUntil == null ? null : other.validUntil.copy();
        this.user = other.user == null ? null : other.user.copy();
        this.subscription = other.subscription == null ? null : other.subscription.copy();
        this.distinct = other.distinct;
        this.createdDate = other.createdDate == null ? null : other.createdDate.copy();
        this.createdBy = other.createdBy == null ? null : other.createdBy.copy();

    }

    @Override
    public UserSubscriptionCriteria copy() {
        return new UserSubscriptionCriteria(this);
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

    public InstantFilter getValidUntil() {
        return validUntil;
    }

    public InstantFilter validUntil() {
        if (validUntil == null) {
            validUntil = new InstantFilter();
        }
        return validUntil;
    }

    public void setValidUntil(InstantFilter validUntil) {
        this.validUntil = validUntil;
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

    public LongFilter getSubscription() {
        return subscription;
    }

    public LongFilter subscription() {
        if (subscription == null) {
            subscription = new LongFilter();
        }
        return subscription;
    }

    public void setSubscription(LongFilter subscription) {
        this.subscription = subscription;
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
        final UserSubscriptionCriteria that = (UserSubscriptionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(validUntil, that.validUntil) &&
            Objects.equals(user, that.user) &&
            Objects.equals(subscription, that.subscription) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, validUntil, user, subscription, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserSubscriptionCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (validUntil != null ? "validUntil=" + validUntil + ", " : "") +
            (user != null ? "user=" + user + ", " : "") +
            (subscription != null ? "subscription=" + subscription + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
