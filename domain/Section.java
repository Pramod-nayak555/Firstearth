package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Section.
 */
@Entity
@Table(name = "section")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Section extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "sname", length = 50, nullable = false)
    private String sname;

    @NotNull
    @Size(max = 255)
    @Column(name = "sdesc", length = 255, nullable = false)
    private String sdesc;

    @Column(name = "sorder")
    private Integer sorder;

    @Column(name = "sduration")
    private Integer sduration;

    @Column(name = "sinterval")
    private Integer sinterval;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    @JsonIgnoreProperties(value = { "category" }, allowSetters = true)
    private Tutorial tutorial;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Section id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSname() {
        return this.sname;
    }

    public Section sname(String sname) {
        this.setSname(sname);
        return this;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getSdesc() {
        return this.sdesc;
    }

    public Section sdesc(String sdesc) {
        this.setSdesc(sdesc);
        return this;
    }

    public void setSdesc(String sdesc) {
        this.sdesc = sdesc;
    }

    public Integer getSorder() {
        return this.sorder;
    }

    public Section sorder(Integer sorder) {
        this.setSorder(sorder);
        return this;
    }

    public void setSorder(Integer sorder) {
        this.sorder = sorder;
    }

    public Integer getSduration() {
        return this.sduration;
    }

    public Section sduration(Integer sduration) {
        this.setSduration(sduration);
        return this;
    }

    public void setSduration(Integer sduration) {
        this.sduration = sduration;
    }

    public Integer getSinterval() {
        return this.sinterval;
    }

    public Section sinterval(Integer sinterval) {
        this.setSinterval(sinterval);
        return this;
    }

    public void setSinterval(Integer sinterval) {
        this.sinterval = sinterval;
    }

    public Status getStatus() {
        return this.status;
    }

    public Section status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Tutorial getTutorial() {
        return this.tutorial;
    }

    public void setTutorial(Tutorial tutorial) {
        this.tutorial = tutorial;
    }

    public Section tutorial(Tutorial tutorial) {
        this.setTutorial(tutorial);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Section)) {
            return false;
        }
        return id != null && id.equals(((Section) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Section{" +
            "id=" + getId() +
            ", sname='" + getSname() + "'" +
            ", sdesc='" + getSdesc() + "'" +
            ", sorder=" + getSorder() +
            ", sduration=" + getSduration() +
            ", sinterval=" + getSinterval() +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
