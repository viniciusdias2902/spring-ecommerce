package tech.viniciusdias.ecommerce.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "tb_billing_address")
public class BillingAddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="billing_adress_id")
    private Long id;
    @Column(name = "street", nullable = false)
    private String street;
    @Column(name = "number", nullable = false)
    private int number;
    @Column(name = "additional_address_information", nullable = true)
    private String additionalAddressInformation;

    public BillingAddressEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getAdditionalAddressInformation() {
        return additionalAddressInformation;
    }

    public void setAdditionalAddressInformation(String additionalAddressInformation) {
        this.additionalAddressInformation = additionalAddressInformation;
    }
}
