package com.ProcessoSeletivoDTI.apinotas.model;

import jakarta.persistence.*;



@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double discipline1;
    private Double discipline2;
    private Double discipline3;
    private Double discipline4;
    private Double discipline5;
    private int frequency;

    @Transient
    private Double average;

    public Student() {
    }

    public Student(Long id, String name, Double discipline1 , Double discipline2, Double discipline3, Double discipline4, Double discipline5) {
        this.id = id;
        this.name = name;
        this.discipline1 = discipline1;
        this.discipline2 = discipline2;
        this.discipline3 = discipline3;
        this.discipline4 = discipline4;
        this.discipline5 = discipline5;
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

    public Double getDiscipline1() {
        return discipline1;
    }

    public void setDiscipline1(Double discipline1) {
        this.discipline1 = discipline1;
    }

    public Double getDiscipline2() {
        return discipline2;
    }

    public void setDiscipline2(Double discipline2) {
        this.discipline2 = discipline2;
    }

    public Double getDiscipline3() {
        return discipline3;
    }

    public void setDiscipline3(Double discipline3) {
        this.discipline3 = discipline3;
    }

    public Double getDiscipline4() {
        return discipline4;
    }

    public void setDiscipline4(Double discipline4) {
        this.discipline4 = discipline4;
    }

    public Double getDiscipline5() {
        return discipline5;
    }

    public void setDiscipline5(Double discipline5) {
        this.discipline5 = discipline5;
    }

    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    public Double getAverage() {
        return average;
    }

    public void setAverage(Double average) {
        this.average = average;
    }

}
