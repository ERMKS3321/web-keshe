package com.xawl.model;

public class Score {
    private Integer id;
    private String sid;
    private Double usual;
    private Double mid;
    private Double finalscore;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSid() {
        return sid;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }

    public Double getUsual() {
        return usual;
    }

    public void setUsual(Double usual) {
        this.usual = usual;
    }

    public Double getMid() {
        return mid;
    }

    public void setMid(Double mid) {
        this.mid = mid;
    }

    public Double getFinalscore() {
        return finalscore;
    }

    public void setFinalscore(Double finalscore) {
        this.finalscore = finalscore;
    }
}