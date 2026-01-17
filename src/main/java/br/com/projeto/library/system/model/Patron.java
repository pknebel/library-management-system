package br.com.projeto.library.system.model;

public class Patron extends User{

    private Address address;

    public Patron(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }

    @Override
    public String getRole() {
        return "Patron";
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

}
