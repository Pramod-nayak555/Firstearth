package com.blute.fearth.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A UserSubscription.
 */
@Entity
@Table(name = "user_subscription")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class UserSubscription extends AbstractAuditingEntity  implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "valid_until")
    private Instant validUntil;

    @Column(name = "user")
    private Long user;

    @Column(name = "subscription")
    private Long subscription;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public UserSubscription id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getValidUntil() {
        return this.validUntil;
    }

    public UserSubscription validUntil(Instant validUntil) {
        this.setValidUntil(validUntil);
        return this;
    }

    public void setValidUntil(Instant validUntil) {
        this.validUntil = validUntil;
    }

    public Long getUser() {
        return this.user;
    }

    public UserSubscription user(Long user) {
        this.setUser(user);
        return this;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getSubscription() {
        return this.subscription;
    }

    public UserSubscription subscription(Long subscription) {
        this.setSubscription(subscription);
        return this;
    }

    public void setSubscription(Long subscription) {
        this.subscription = subscription;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UserSubscription)) {
            return false;
        }
        return id != null && id.equals(((UserSubscription) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserSubscription{" +
            "id=" + getId() +
            ", validUntil='" + getValidUntil() + "'" +
            ", user=" + getUser() +
            ", subscription=" + getSubscription() +
            "}";
    }
}
