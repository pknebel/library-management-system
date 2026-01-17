package br.com.projeto.library.system.model;

public class Address {

    private Long adressId;
    private String uf;
    private String city;
    private String borough;
    private String street;
    private int number;

    public Long getAddressId() {
        return adressId;
    }
    public void setAddressId(Long adressId) {
        this.adressId = adressId;
    }
    public String getUf() {
        return uf;
    }
    public void setUf(String uf) {
        this.uf = uf;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getBorough() {
        return borough;
    }
    public void setBorough(String borough) {
        this.borough = borough;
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

}
