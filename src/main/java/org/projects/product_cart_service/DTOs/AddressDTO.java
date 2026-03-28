package org.projects.product_cart_service.DTOs;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO {
    private String userID;
    private String ReceiverNameOnAddress;
    private Long MobileNum;
    private String AddressType;
    private String Address1;
    private String Address2;
    private String Landmark;
    private String City;
    private String State;
    private String Pincode;

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getReceiverNameOnAddress() {
        return ReceiverNameOnAddress;
    }

    public void setReceiverNameOnAddress(String receiverNameOnAddress) {
        ReceiverNameOnAddress = receiverNameOnAddress;
    }

    public Long getMobileNum() {
        return MobileNum;
    }

    public void setMobileNum(Long mobileNum) {
        MobileNum = mobileNum;
    }

    public String getAddressType() {
        return AddressType;
    }

    public void setAddressType(String addressType) {
        AddressType = addressType;
    }

    public String getAddress1() {
        return Address1;
    }

    public void setAddress1(String address1) {
        Address1 = address1;
    }

    public String getAddress2() {
        return Address2;
    }

    public void setAddress2(String address2) {
        Address2 = address2;
    }

    public String getLandmark() {
        return Landmark;
    }

    public void setLandmark(String landmark) {
        Landmark = landmark;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getState() {
        return State;
    }

    public void setState(String state) {
        State = state;
    }

    public String getPincode() {
        return Pincode;
    }

    public void setPincode(String pincode) {
        Pincode = pincode;
    }
}
