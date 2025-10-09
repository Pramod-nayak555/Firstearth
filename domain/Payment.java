package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Payment.
 */
@Entity
@Table(name = "payment")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Payment extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "method", length = 50, nullable = false)
    private String method;

    @Column(name = "amnt_paid")
    private Float amntPaid;

    @NotNull
    @Size(max = 512)
    @Column(name = "trans_id", length = 512, nullable = false)
    private String transId;

    @NotNull
    @Size(max = 512)
    @Column(name = "trans_remarks", length = 512, nullable = false)
    private String transRemarks;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private PaymentStatus status;

    @JsonIgnoreProperties(value = { "user", "property" }, allowSetters = true)
    @OneToOne
    @JoinColumn(unique = true)
    private Dispatch dispatch;

    @ManyToOne
    private User user;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Payment id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMethod() {
        return this.method;
    }

    public Payment method(String method) {
        this.setMethod(method);
        return this;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Float getAmntPaid() {
        return this.amntPaid;
    }

    public Payment amntPaid(Float amntPaid) {
        this.setAmntPaid(amntPaid);
        return this;
    }

    public void setAmntPaid(Float amntPaid) {
        this.amntPaid = amntPaid;
    }

    public String getTransId() {
        return this.transId;
    }

    public Payment transId(String transId) {
        this.setTransId(transId);
        return this;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getTransRemarks() {
        return this.transRemarks;
    }

    public Payment transRemarks(String transRemarks) {
        this.setTransRemarks(transRemarks);
        return this;
    }

    public void setTransRemarks(String transRemarks) {
        this.transRemarks = transRemarks;
    }

    public PaymentStatus getStatus() {
        return this.status;
    }

    public Payment status(PaymentStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public Dispatch getDispatch() {
        return this.dispatch;
    }

    public void setDispatch(Dispatch dispatch) {
        this.dispatch = dispatch;
    }

    public Payment dispatch(Dispatch dispatch) {
        this.setDispatch(dispatch);
        return this;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Payment user(User user) {
        this.setUser(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Payment)) {
            return false;
        }
        return id != null && id.equals(((Payment) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Payment{" +
            "id=" + getId() +
            ", method='" + getMethod() + "'" +
            ", amntPaid=" + getAmntPaid() +
            ", transId='" + getTransId() + "'" +
            ", transRemarks='" + getTransRemarks() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
