package com.foo;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.EntityListeners;
import dev.morphia.annotations.Id;

import java.util.Objects;
import java.util.UUID;

@EntityListeners(MyEntityListener.class)
@Entity
public class MyEntity {
    @Id
    private String id = UUID.randomUUID().toString();
    private String name;
    private SubEntity subEntity;


    public String getId() {
        return id;
    }

    public MyEntity setId(final String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public MyEntity setName(final String name) {
        this.name = name;
        return this;
    }

    public SubEntity getSubEntity() {
        return subEntity;
    }

    public MyEntity setSubEntity(final SubEntity subEntity) {
        this.subEntity = subEntity;
        return this;
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof MyEntity)) return false;
        final MyEntity myEntity = (MyEntity) o;
        return Objects.equals(getId(), myEntity.getId()) && Objects.equals(getName(), myEntity.getName()) && Objects.equals(getSubEntity(), myEntity.getSubEntity());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getSubEntity());
    }

    @Override
    public String toString() {
        return "MyEntity{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", subEntity=" + subEntity +
                '}';
    }
}
