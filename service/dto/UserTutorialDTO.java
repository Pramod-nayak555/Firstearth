package com.blute.fearth.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.blute.fearth.domain.UserTutorial} entity.
 */
public class UserTutorialDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    private Instant tutorialStart;

    private Long user;

    private Long tutorial;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getTutorialStart() {
        return tutorialStart;
    }

    public void setTutorialStart(Instant tutorialStart) {
        this.tutorialStart = tutorialStart;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getTutorial() {
        return tutorial;
    }

    public void setTutorial(Long tutorial) {
        this.tutorial = tutorial;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UserTutorialDTO)) {
            return false;
        }

        UserTutorialDTO userTutorialDTO = (UserTutorialDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, userTutorialDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserTutorialDTO{" +
            "id=" + getId() +
            ", tutorialStart='" + getTutorialStart() + "'" +
            ", user=" + getUser() +
            ", tutorial=" + getTutorial() +
            "}";
    }
}
