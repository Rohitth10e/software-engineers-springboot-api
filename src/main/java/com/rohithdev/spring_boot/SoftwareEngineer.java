package com.rohithdev.spring_boot;

import java.util.Objects;
import java.util.List;

public class SoftwareEngineer {
    private Integer id;
    private String name;
    private List<String> techStack;

    public SoftwareEngineer(Integer id, String name, List<String> techStack){
        this.id = id;
        this.name = name;
        this.techStack = techStack;
    }

    public void setId(Integer id){
        this.id = id;
    }

    public Integer getId(){
       return id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setTechStack(List<String> techStack){
        this.techStack = techStack;
    }

    public List<String> getTechStack(){
        return techStack;
    }

    @Override
    public boolean equals(Object o){
        if(o == null || getClass() != o.getClass()) return false;
        SoftwareEngineer that = (SoftwareEngineer) o;
        return Objects.equals(id, this.id) && Objects.equals(name, this.name) && Objects.equals(techStack, this.techStack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, techStack);
    }
}
