package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.EntityType;
import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A CategoryRef.
 */
@Entity
@Table(name = "category_ref")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CategoryRef extends AbstractAuditingEntity  implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "cname", length = 50, nullable = false)
    private String cname;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "etype", nullable = false)
    private EntityType etype;

    @NotNull
    @Size(max = 50)
    @Column(name = "type", length = 50, nullable = false)
    private String type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CategoryRef id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCname() {
        return this.cname;
    }

    public CategoryRef cname(String cname) {
        this.setCname(cname);
        return this;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public EntityType getEtype() {
        return this.etype;
    }

    public CategoryRef etype(EntityType etype) {
        this.setEtype(etype);
        return this;
    }

    public void setEtype(EntityType etype) {
        this.etype = etype;
    }

    public String getType() {
        return this.type;
    }

    public CategoryRef type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Status getStatus() {
        return this.status;
    }

    public CategoryRef status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CategoryRef)) {
            return false;
        }
        return id != null && id.equals(((CategoryRef) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CategoryRef{" +
            "id=" + getId() +
            ", cname='" + getCname() + "'" +
            ", etype='" + getEtype() + "'" +
            ", type='" + getType() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
