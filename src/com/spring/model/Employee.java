
package com.spring.model;

import com.spring.model.Address;
import java.util.List;



public class Employee {
    private int id;
    private String name;
    private Address addr;
    private List<Address> addrs;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Employee(int id, String name, Address addr) {
        this.id = id;
        this.name = name;
        this.addr = addr;
    }

    public Employee(int id, String name, Address addr, List<Address> addrs) {
        this.id = id;
        this.name = name;
        this.addr = addr;
        this.addrs = addrs;
    }

    public void showEmployee(){
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Address: " + addr.toString());
        for (Address addr1 : addrs) {
            System.out.println("Address: " + addr1);
        }
        //System.out.println("Address: " + addrs.toString());
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddr() {
        return addr;
    }

    public void setAddr(Address addr) {
        this.addr = addr;
    }

    public List<Address> getAddrs() {
        return addrs;
    }

    public void setAddrs(List<Address> addrs) {
        this.addrs = addrs;
    }
    
    
}
