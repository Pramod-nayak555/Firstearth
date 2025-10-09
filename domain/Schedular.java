package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Schedular.
 */
@Entity
@Table(name = "schedular")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Schedular extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "jobname", length = 50, nullable = false)
    private String jobname;

    @NotNull
    @Column(name = "refid", nullable = false)
    private Long refid;

    @Size(max = 255)
    @Column(name = "triggertime", length = 255)
    private String triggertime;

    @Column(name = "triggerinterval")
    private Integer triggerinterval;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    private CategoryRef category;

    @ManyToOne
    private CategoryRef triggertype;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Schedular id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobname() {
        return this.jobname;
    }

    public Schedular jobname(String jobname) {
        this.setJobname(jobname);
        return this;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }

    public Long getRefid() {
        return this.refid;
    }

    public Schedular refid(Long refid) {
        this.setRefid(refid);
        return this;
    }

    public void setRefid(Long refid) {
        this.refid = refid;
    }

    public String getTriggertime() {
        return this.triggertime;
    }

    public Schedular triggertime(String triggertime) {
        this.setTriggertime(triggertime);
        return this;
    }

    public void setTriggertime(String triggertime) {
        this.triggertime = triggertime;
    }

    public Integer getTriggerinterval() {
        return this.triggerinterval;
    }

    public Schedular triggerinterval(Integer triggerinterval) {
        this.setTriggerinterval(triggerinterval);
        return this;
    }

    public void setTriggerinterval(Integer triggerinterval) {
        this.triggerinterval = triggerinterval;
    }

    public Status getStatus() {
        return this.status;
    }

    public Schedular status(Status status) {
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

    public Schedular category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    public CategoryRef getTriggertype() {
        return this.triggertype;
    }

    public void setTriggertype(CategoryRef categoryRef) {
        this.triggertype = categoryRef;
    }

    public Schedular triggertype(CategoryRef categoryRef) {
        this.setTriggertype(categoryRef);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Schedular)) {
            return false;
        }
        return id != null && id.equals(((Schedular) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Schedular{" +
            "id=" + getId() +
            ", jobname='" + getJobname() + "'" +
            ", refid=" + getRefid() +
            ", triggertime='" + getTriggertime() + "'" +
            ", triggerinterval=" + getTriggerinterval() +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
