package com.foo;

import dev.morphia.annotations.Entity;

import java.util.Objects;
import java.util.UUID;

@Entity
public class SubEntity {
    private String id = UUID.randomUUID().toString();
    private String name;
    private String description;

    public String getId() {
        return id;
    }

    public SubEntity setId(final String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public SubEntity setName(final String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public SubEntity setDescription(final String description) {
        this.description = description;
        return this;
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof SubEntity)) return false;
        final SubEntity subEntity = (SubEntity) o;
        return Objects.equals(getId(), subEntity.getId()) && Objects.equals(getName(), subEntity.getName()) && Objects.equals(getDescription(), subEntity.getDescription());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getDescription());
    }

    @Override
    public String toString() {
        return "SubEntity{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
