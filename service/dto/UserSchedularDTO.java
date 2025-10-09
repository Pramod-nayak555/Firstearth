package com.blute.fearth.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.blute.fearth.domain.UserSchedular} entity.
 */
public class UserSchedularDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    private Long user;

    private Long schedule;

    private Long notification;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getSchedule() {
        return schedule;
    }

    public void setSchedule(Long schedule) {
        this.schedule = schedule;
    }

    public Long getNotification() {
        return notification;
    }

    public void setNotification(Long notification) {
        this.notification = notification;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UserSchedularDTO)) {
            return false;
        }

        UserSchedularDTO userSchedularDTO = (UserSchedularDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, userSchedularDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UserSchedularDTO{" +
            "id=" + getId() +
            ", user=" + getUser() +
            ", schedule=" + getSchedule() +
            ", notification=" + getNotification() +
            "}";
    }
}
