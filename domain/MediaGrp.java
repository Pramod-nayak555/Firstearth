package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MediaGrp.
 */
@Entity
@Table(name = "media_grp")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class MediaGrp extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 255)
    @Column(name = "mmdesc", length = 255, nullable = false)
    private String mmdesc;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    private CategoryRef category;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MediaGrp id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMmdesc() {
        return this.mmdesc;
    }

    public MediaGrp mmdesc(String mmdesc) {
        this.setMmdesc(mmdesc);
        return this;
    }

    public void setMmdesc(String mmdesc) {
        this.mmdesc = mmdesc;
    }

    public Status getStatus() {
        return this.status;
    }

    public MediaGrp status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public CategoryRef getCategory() {
        return this.category;
    }

    public void setCategory(CategoryRef categoryRef) {
        this.category = categoryRef;
    }

    public MediaGrp category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MediaGrp)) {
            return false;
        }
        return id != null && id.equals(((MediaGrp) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MediaGrp{" +
            "id=" + getId() +
            ", mmdesc='" + getMmdesc() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
