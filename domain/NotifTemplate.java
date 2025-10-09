package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.NotificationStatus;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A NotifTemplate.
 */
@Entity
@Table(name = "notif_template")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class NotifTemplate extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "ntitle", length = 50, nullable = false)
    private String ntitle;

    @NotNull
    @Size(max = 255)
    @Column(name = "ndesc", length = 255, nullable = false)
    private String ndesc;

    @Enumerated(EnumType.STRING)
    @Column(name = "nstatus")
    private NotificationStatus nstatus;

    @ManyToOne
    private CategoryRef category;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public NotifTemplate id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNtitle() {
        return this.ntitle;
    }

    public NotifTemplate ntitle(String ntitle) {
        this.setNtitle(ntitle);
        return this;
    }

    public void setNtitle(String ntitle) {
        this.ntitle = ntitle;
    }

    public String getNdesc() {
        return this.ndesc;
    }

    public NotifTemplate ndesc(String ndesc) {
        this.setNdesc(ndesc);
        return this;
    }

    public void setNdesc(String ndesc) {
        this.ndesc = ndesc;
    }

    public NotificationStatus getNstatus() {
        return this.nstatus;
    }

    public NotifTemplate nstatus(NotificationStatus nstatus) {
        this.setNstatus(nstatus);
        return this;
    }

    public void setNstatus(NotificationStatus nstatus) {
        this.nstatus = nstatus;
    }

    public CategoryRef getCategory() {
        return this.category;
    }

    public void setCategory(CategoryRef categoryRef) {
        this.category = categoryRef;
    }

    public NotifTemplate category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotifTemplate)) {
            return false;
        }
        return id != null && id.equals(((NotifTemplate) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotifTemplate{" +
            "id=" + getId() +
            ", ntitle='" + getNtitle() + "'" +
            ", ndesc='" + getNdesc() + "'" +
            ", nstatus='" + getNstatus() + "'" +
            "}";
    }
}
