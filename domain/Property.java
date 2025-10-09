package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Property.
 */
@Entity
@Table(name = "property")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Property extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "address")
    private String address;

    @Column(name = "addressmore")
    private String addressmore;

    @Column(name = "lat")
    private Float lat;

    @Column(name = "lang")
    private Float lang;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @OneToOne
    @JoinColumn(unique = true)
    private User user;

    @ManyToOne
    private CategoryRef category;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Property id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return this.address;
    }

    public Property address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddressmore() {
        return this.addressmore;
    }

    public Property addressmore(String addressmore) {
        this.setAddressmore(addressmore);
        return this;
    }

    public void setAddressmore(String addressmore) {
        this.addressmore = addressmore;
    }

    public Float getLat() {
        return this.lat;
    }

    public Property lat(Float lat) {
        this.setLat(lat);
        return this;
    }

    public void setLat(Float lat) {
        this.lat = lat;
    }

    public Float getLang() {
        return this.lang;
    }

    public Property lang(Float lang) {
        this.setLang(lang);
        return this;
    }

    public void setLang(Float lang) {
        this.lang = lang;
    }

    public Status getStatus() {
        return this.status;
    }

    public Property status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Property user(User user) {
        this.setUser(user);
        return this;
    }

    public CategoryRef getCategory() {
        return this.category;
    }

    public void setCategory(CategoryRef categoryRef) {
        this.category = categoryRef;
    }

    public Property category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Property)) {
            return false;
        }
        return id != null && id.equals(((Property) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Property{" +
            "id=" + getId() +
            ", address='" + getAddress() + "'" +
            ", addressmore='" + getAddressmore() + "'" +
            ", lat=" + getLat() +
            ", lang=" + getLang() +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
