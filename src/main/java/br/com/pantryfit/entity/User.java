package br.com.pantryfit.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "display_name", nullable = false)
    private String displayName;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Meal> meals = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PantryItem> pantryItems = new ArrayList<>();

    protected User() {
    }

    public User(String username, String passwordHash, String displayName) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.displayName = displayName;
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
        normalizeUsername();
    }

    @PreUpdate
    protected void onUpdate() {
        normalizeUsername();
    }

    private void normalizeUsername() {
        if (username != null) {
            username = username.toLowerCase(Locale.ROOT);
        }
    }

    public void addMeal(Meal meal) {
        meals.add(meal);
        meal.setUser(this);
    }

    public void removeMeal(Meal meal) {
        meals.remove(meal);
        meal.setUser(null);
    }

    public void addPantryItem(PantryItem pantryItem) {
        pantryItems.add(pantryItem);
        pantryItem.setUser(this);
    }

    public void removePantryItem(PantryItem pantryItem) {
        pantryItems.remove(pantryItem);
        pantryItem.setUser(null);
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public List<Meal> getMeals() {
        return meals;
    }

    public List<PantryItem> getPantryItems() {
        return pantryItems;
    }
}
