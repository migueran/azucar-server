package com.mrando.azucardj.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Networks")
public class Network {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  @Column(nullable = false, unique = true)
  private String name;
  @OneToMany(
    targetEntity = Contact.class,
    fetch = FetchType.LAZY,
    mappedBy = "network"
  )
  private List<Contact> contact;

    public Network() {
    }

    public Network(Integer id, String name) {
      this.id = id;
      this.name = name;
    }

    public Network(String name) {
      this.name = name;
    }

  public Integer getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String toString() {
    return "Network{" +
      "id=" + id +
      ", name='" + name + '\'' +
      '}';
  }

  public Network orElse(Object object) {
    System.err.println("Error" + object.toString());
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'orElse'");
  }

}

