package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.PaymentStatus;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Payment} entity.
 */
public class PaymentDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String method;

    private Float amntPaid;

    @NotNull
    @Size(max = 512)
    private String transId;

    @NotNull
    @Size(max = 512)
    private String transRemarks;

    private PaymentStatus status;

    private DispatchDTO dispatch;

    private UserDTO user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Float getAmntPaid() {
        return amntPaid;
    }

    public void setAmntPaid(Float amntPaid) {
        this.amntPaid = amntPaid;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public String getTransRemarks() {
        return transRemarks;
    }

    public void setTransRemarks(String transRemarks) {
        this.transRemarks = transRemarks;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public DispatchDTO getDispatch() {
        return dispatch;
    }

    public void setDispatch(DispatchDTO dispatch) {
        this.dispatch = dispatch;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentDTO)) {
            return false;
        }

        PaymentDTO paymentDTO = (PaymentDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, paymentDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaymentDTO{" +
            "id=" + getId() +
            ", method='" + getMethod() + "'" +
            ", amntPaid=" + getAmntPaid() +
            ", transId='" + getTransId() + "'" +
            ", transRemarks='" + getTransRemarks() + "'" +
            ", status='" + getStatus() + "'" +
            ", dispatch=" + getDispatch() +
            ", user=" + getUser() +
            "}";
    }
}
