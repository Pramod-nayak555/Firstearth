package com.blute.fearth.domain;

import java.io.Serializable;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A UserSchedular.
 */
@Entity
@Table(name = "user_schedular")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class UserSchedular extends AbstractAuditingEntity  implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "user")
    private Long user;

    @Column(name = "schedule")
    private Long schedule;

    @Column(name = "notification")
    private Long notification;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public UserSchedular id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUser() {
        return this.user;
    }

    public UserSchedular user(Long user) {
        this.setUser(user);
        return this;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getSchedule() {
        return this.schedule;
    }

    public UserSchedular schedule(Long schedule) {
        this.setSchedule(schedule);
        return this;
    }

    public void setSchedule(Long schedule) {
        this.schedule = schedule;
    }

    public Long getNotification() {
        return this.notification;
    }

    public UserSchedular notification(Long notification) {
        this.setNotification(notification);
        return this;
    }

    public void setNotification(Long notification) {
        this.notification = notification;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UserSchedular)) {
            return false;
        }
        return id != null && id.equals(((UserSchedular) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserSchedular{" +
            "id=" + getId() +
            ", user=" + getUser() +
            ", schedule=" + getSchedule() +
            ", notification=" + getNotification() +
            "}";
    }
}
