package com.example.events_management.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    @Column(name = "category_id", nullable = false)
    private Integer categoryId;

    @Column(name = "category_name", nullable = false, length = 100)
    private String categoryName;

    @OneToMany(mappedBy = "category")
    private Set<Event> events = new LinkedHashSet<>();

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "create_datetime", nullable = false)
    private Instant createDatetime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "modified_datetime", nullable = false)
    private Instant modifiedDatetime;

    public Instant getModifiedDatetime() {
        return modifiedDatetime;
    }

    public void setModifiedDatetime(Instant modifiedDatetime) {
        this.modifiedDatetime = modifiedDatetime;
    }

    public Instant getCreateDatetime() {
        return createDatetime;
    }

    public void setCreateDatetime(Instant createDatetime) {
        this.createDatetime = createDatetime;
    }

    public Set<Event> getEvents() {
        return events;
    }

    public void setEvents(Set<Event> events) {
        this.events = events;
    }

    public Integer getId() {
        return categoryId;
    }

    public void setId(Integer id) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

}