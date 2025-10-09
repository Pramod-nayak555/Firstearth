package com.blute.fearth.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.blute.fearth.domain.Orders} entity.
 */
public class OrdersDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    private Integer qnty;

    private UserDTO user;

    private MerchandizeDTO merchandize;

    private DispatchDTO discpatch;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQnty() {
        return qnty;
    }

    public void setQnty(Integer qnty) {
        this.qnty = qnty;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public MerchandizeDTO getMerchandize() {
        return merchandize;
    }

    public void setMerchandize(MerchandizeDTO merchandize) {
        this.merchandize = merchandize;
    }

    public DispatchDTO getDiscpatch() {
        return discpatch;
    }

    public void setDiscpatch(DispatchDTO discpatch) {
        this.discpatch = discpatch;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OrdersDTO)) {
            return false;
        }

        OrdersDTO ordersDTO = (OrdersDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, ordersDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrdersDTO{" +
            "id=" + getId() +
            ", qnty=" + getQnty() +
            ", user=" + getUser() +
            ", merchandize=" + getMerchandize() +
            ", discpatch=" + getDiscpatch() +
            "}";
    }
}
