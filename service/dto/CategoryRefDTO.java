package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.EntityType;
import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.CategoryRef} entity.
 */
public class CategoryRefDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String cname;

    @NotNull
    private EntityType etype;

    @NotNull
    @Size(max = 50)
    private String type;

    private Status status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public EntityType getEtype() {
        return etype;
    }

    public void setEtype(EntityType etype) {
        this.etype = etype;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CategoryRefDTO)) {
            return false;
        }

        CategoryRefDTO categoryRefDTO = (CategoryRefDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, categoryRefDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CategoryRefDTO{" +
            "id=" + getId() +
            ", cname='" + getCname() + "'" +
            ", etype='" + getEtype() + "'" +
            ", type='" + getType() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
