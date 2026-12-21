package org.example;

import jakarta.persistence.*;

import java.util.List;

@Entity
//@Table(name = "alien_table_temp")
public class Alien {

    @Id
    private int aid;
    private String aname;

    //by default it is lazy fetch
    @OneToMany(fetch = FetchType.EAGER)
    private List<Laptop> laptops;
    private String tech;

//    @OneToOne
//    public Laptop laptop;


    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", laptops=" + laptops +
                ", tech='" + tech + '\'' +
                '}';
    }
}
