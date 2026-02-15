package com.javarush.finalproject.entity;

public interface AbstractEntity {
    Long getId();
    void setId(Long id);
    default String getImage(){
        return this.getClass().getSimpleName().toLowerCase() + this.getId();
    }
}
