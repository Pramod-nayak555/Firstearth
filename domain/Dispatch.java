package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.DispatchStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Dispatch.
 */
@Entity
@Table(name = "dispatch")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Dispatch extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "amount")
    private Float amount;

    @NotNull
    @Size(max = 255)
    @Column(name = "remarks", length = 255, nullable = false)
    private String remarks;

    @Column(name = "dispatchdate")
    private Instant dispatchdate;

    @NotNull
    @Size(max = 255)
    @Column(name = "dispatched", length = 255, nullable = false)
    private String dispatched;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private DispatchStatus status;

    @ManyToOne
    private User user;

    @ManyToOne
    @JsonIgnoreProperties(value = { "user", "category" }, allowSetters = true)
    private Property property;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Dispatch id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Float getAmount() {
        return this.amount;
    }

    public Dispatch amount(Float amount) {
        this.setAmount(amount);
        return this;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public Dispatch remarks(String remarks) {
        this.setRemarks(remarks);
        return this;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Instant getDispatchdate() {
        return this.dispatchdate;
    }

    public Dispatch dispatchdate(Instant dispatchdate) {
        this.setDispatchdate(dispatchdate);
        return this;
    }

    public void setDispatchdate(Instant dispatchdate) {
        this.dispatchdate = dispatchdate;
    }

    public String getDispatched() {
        return this.dispatched;
    }

    public Dispatch dispatched(String dispatched) {
        this.setDispatched(dispatched);
        return this;
    }

    public void setDispatched(String dispatched) {
        this.dispatched = dispatched;
    }

    public DispatchStatus getStatus() {
        return this.status;
    }

    public Dispatch status(DispatchStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(DispatchStatus status) {
        this.status = status;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Dispatch user(User user) {
        this.setUser(user);
        return this;
    }

    public Property getProperty() {
        return this.property;
    }

    public void setProperty(Property property) {
        this.property = property;
    }

    public Dispatch property(Property property) {
        this.setProperty(property);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Dispatch)) {
            return false;
        }
        return id != null && id.equals(((Dispatch) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Dispatch{" +
            "id=" + getId() +
            ", amount=" + getAmount() +
            ", remarks='" + getRemarks() + "'" +
            ", dispatchdate='" + getDispatchdate() + "'" +
            ", dispatched='" + getDispatched() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
