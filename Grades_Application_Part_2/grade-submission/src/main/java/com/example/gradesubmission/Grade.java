package com.example.gradesubmission;

public class Grade {
    private String firstname;
    private String lastname;
    private String subject;
    private String score;
    private String grade;

    
    public Grade(String firstname, String lastname, String subject, String score, String grade) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.subject = subject;
        this.score = score;
        this.grade = grade;
      
    }

    public Grade() {
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    
 
}
