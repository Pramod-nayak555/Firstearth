package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.blute.fearth.domain.Property} entity.
 */
public class PropertyDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    private String address;

    private String addressmore;

    private Float lat;

    private Float lang;

    private Status status;

    private UserDTO user;

    private CategoryRefDTO category;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddressmore() {
        return addressmore;
    }

    public void setAddressmore(String addressmore) {
        this.addressmore = addressmore;
    }

    public Float getLat() {
        return lat;
    }

    public void setLat(Float lat) {
        this.lat = lat;
    }

    public Float getLang() {
        return lang;
    }

    public void setLang(Float lang) {
        this.lang = lang;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public CategoryRefDTO getCategory() {
        return category;
    }

    public void setCategory(CategoryRefDTO category) {
        this.category = category;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PropertyDTO)) {
            return false;
        }

        PropertyDTO propertyDTO = (PropertyDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, propertyDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PropertyDTO{" +
            "id=" + getId() +
            ", address='" + getAddress() + "'" +
            ", addressmore='" + getAddressmore() + "'" +
            ", lat=" + getLat() +
            ", lang=" + getLang() +
            ", status='" + getStatus() + "'" +
            ", user=" + getUser() +
            ", category=" + getCategory() +
            "}";
    }
}
