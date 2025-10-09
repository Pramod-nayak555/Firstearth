package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.DispatchStatus;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Dispatch} entity.
 */
public class DispatchDTO extends AbstractAuditingDTO  implements Serializable {

    private Long id;

    private Float amount;

    @NotNull
    @Size(max = 255)
    private String remarks;

    private Instant dispatchdate;

    @NotNull
    @Size(max = 255)
    private String dispatched;

    private DispatchStatus status;

    private UserDTO user;

    private PropertyDTO property;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Instant getDispatchdate() {
        return dispatchdate;
    }

    public void setDispatchdate(Instant dispatchdate) {
        this.dispatchdate = dispatchdate;
    }

    public String getDispatched() {
        return dispatched;
    }

    public void setDispatched(String dispatched) {
        this.dispatched = dispatched;
    }

    public DispatchStatus getStatus() {
        return status;
    }

    public void setStatus(DispatchStatus status) {
        this.status = status;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public PropertyDTO getProperty() {
        return property;
    }

    public void setProperty(PropertyDTO property) {
        this.property = property;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DispatchDTO)) {
            return false;
        }

        DispatchDTO dispatchDTO = (DispatchDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, dispatchDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DispatchDTO{" +
            "id=" + getId() +
            ", amount=" + getAmount() +
            ", remarks='" + getRemarks() + "'" +
            ", dispatchdate='" + getDispatchdate() + "'" +
            ", dispatched='" + getDispatched() + "'" +
            ", status='" + getStatus() + "'" +
            ", user=" + getUser() +
            ", property=" + getProperty() +
            "}";
    }
}
