package com.spring.core;


public class DelivaryAddress {
private int address_id;
private String addressLine1;
private String addressLine2;
private String district;
private String state;
private String country;
private String pincode;
public int getAddress_id() {
	return address_id;
}
public void setAddress_id(int address_id) {
	this.address_id = address_id;
}
public String getAddressLine1() {
	return addressLine1;
}
public void setAddressLine1(String addressLine1) {
	this.addressLine1 = addressLine1;
}
public String getAddressLine2() {
	return addressLine2;
}
public void setAddressLine2(String addressLine2) {
	this.addressLine2 = addressLine2;
}
public String getDistrict() {
	return district;
}
public void setDistrict(String district) {
	this.district = district;
}
public String getState() {
	return state;
}
public void setState(String state) {
	this.state = state;
}
public String getCountry() {
	return country;
}
public void setCountry(String country) {
	this.country = country;
}
public String getPincode() {
	return pincode;
}
public void setPincode(String pincode) {
	this.pincode = pincode;
}
@Override
public String toString() {
	return "DelivaryAddress [address_id=" + address_id + ", addressLine1=" + addressLine1 + ", addressLine2="
			+ addressLine2 + ", district=" + district + ", state=" + state + ", country=" + country + ", pincode="
			+ pincode + "]";
}

}
