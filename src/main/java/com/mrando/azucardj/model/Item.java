package com.mrando.azucardj.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Items")
public class Item {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  @Column(name = "init_time")
  private int initTime;
  @Column(name = "end_time")
  private int endTime;
  @ManyToMany(targetEntity = User.class, fetch = FetchType.EAGER)
  @JoinTable(name = "item_owner", joinColumns = @JoinColumn(name = "id_owner"), inverseJoinColumns = @JoinColumn(name = "id_artist"))
  private List<User> owner;
  @OneToOne(targetEntity = Theme.class, cascade = CascadeType.PERSIST)
  @JoinColumn(name = "id_theme")
  private Theme theme;
  //@ManyToOne(targetEntity = DjList.class)
  @ManyToMany(targetEntity = DjList.class, fetch = FetchType.EAGER)
  @JoinTable(
    name = "item_djlist",
    joinColumns = @JoinColumn(name = "id_item", referencedColumnName = "id"),
    inverseJoinColumns = @JoinColumn(name = "id_djlist", referencedColumnName = "id")
  )
  private List<DjList> djLists = new ArrayList<>();

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public void setInitTime(int initTime) {
    this.initTime = initTime;
  }

  public int getInitTime() {
    return initTime;
  }

  public void setEndTime(int endTime) {
    this.endTime = endTime;
  }

  public int getEndTime() {
    return endTime;
  }

  public List<User> getIdOwner() {
    return owner;
  }

  public void setidOwner(List<User> owner) {
    this.owner = owner;
  }

  public Theme getIdTheme() {
    return theme;
  }

  public void setIdTheme(Theme idTheme) {
    this.theme = idTheme;
  }

  public List<DjList> getDjLists() {
    return djLists.isEmpty() ? List.of() : djLists;
  }

  public void setDjLists(List<DjList> djLists ) {
    this.djLists = djLists;
  }

  public String toString() {
    return "Item{" +
      "id=" + id +
      ", initTime=" + initTime +
      ", endTime=" + endTime +
      ", idOwner=" + owner +
      ", idTheme=" + theme +
      '}';
  }
}