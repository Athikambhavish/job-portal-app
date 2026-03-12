package com.mahmudalam.jobportal.spring_boot_job_portal_app.model;

import javax.persistence.*;
import java.util.Arrays;

@Entity
@Table(name = "job_posts")
public class JobPostModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String profile;

    @Column(columnDefinition = "TEXT")
    private String desc;

    @Column(nullable = false)
    private int exp;

    /**
     * Techs stored as comma-separated string in MySQL.
     * Converted to/from String[] via JPA lifecycle callbacks.
     */
    @Column(name = "techs", columnDefinition = "TEXT")
    private String techsRaw;

    @Transient
    private String[] techs;

    public JobPostModel() {}

    @PostLoad
    private void postLoad() {
        this.techs = (techsRaw != null && !techsRaw.isEmpty())
                ? techsRaw.split(",") : new String[0];
    }

    @PrePersist
    @PreUpdate
    private void prePersist() {
        if (techs != null) this.techsRaw = String.join(",", techs);
    }

    public Long getId() { return id; }

    public String getProfile() { return profile; }
    public void setProfile(String profile) { this.profile = profile; }

    public String getDesc() { return desc; }
    public void setDesc(String desc) { this.desc = desc; }

    public int getExp() { return exp; }
    public void setExp(int exp) { this.exp = exp; }

    public String[] getTechs() {
        if (techs == null) postLoad();
        return techs;
    }
    public void setTechs(String[] techs) {
        this.techs = techs;
        if (techs != null) this.techsRaw = String.join(",", techs);
    }

    @Override
    public String toString() {
        return "JobPostModel{profile='" + profile + "', desc='" + desc +
               "', exp=" + exp + ", techs=" + Arrays.toString(techs) + '}';
    }
}
