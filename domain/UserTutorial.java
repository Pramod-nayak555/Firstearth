package com.blute.fearth.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A UserTutorial.
 */
@Entity
@Table(name = "user_tutorial")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class UserTutorial extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "tutorial_start")
    private Instant tutorialStart;

    @Column(name = "user")
    private Long user;

    @Column(name = "tutorial")
    private Long tutorial;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public UserTutorial id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getTutorialStart() {
        return this.tutorialStart;
    }

    public UserTutorial tutorialStart(Instant tutorialStart) {
        this.setTutorialStart(tutorialStart);
        return this;
    }

    public void setTutorialStart(Instant tutorialStart) {
        this.tutorialStart = tutorialStart;
    }

    public Long getUser() {
        return this.user;
    }

    public UserTutorial user(Long user) {
        this.setUser(user);
        return this;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getTutorial() {
        return this.tutorial;
    }

    public UserTutorial tutorial(Long tutorial) {
        this.setTutorial(tutorial);
        return this;
    }

    public void setTutorial(Long tutorial) {
        this.tutorial = tutorial;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UserTutorial)) {
            return false;
        }
        return id != null && id.equals(((UserTutorial) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserTutorial{" +
            "id=" + getId() +
            ", tutorialStart='" + getTutorialStart() + "'" +
            ", user=" + getUser() +
            ", tutorial=" + getTutorial() +
            "}";
    }
}
