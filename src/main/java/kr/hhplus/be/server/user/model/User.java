package kr.hhplus.be.server.user.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long point;

    public void addPoint(Long amount) {
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Amount to add must be positive");
        }
        this.point += amount;
    }

    public void subtractPoint(Long amount) {
        if (amount == null || amount == 0) {
            return;
        }
        if (this.point - amount < 0) {
            throw new IllegalArgumentException("Insufficient points: Current balance is " + this.point);
        }
        this.point -= amount;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Long getPoint() {
        return point;
    }
    public void setPoint(Long point) {
        this.point = point;
    }

    public User() {
    }
    public User(String name, Long point) {
        this.name = name;
        this.point = point;
    }
    public User(Long id, String name, Long point) {
        this.id = id;
        this.name = name;
        this.point = point;
    }
}