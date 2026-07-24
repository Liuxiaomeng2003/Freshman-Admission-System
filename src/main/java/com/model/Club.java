package com.model;
public class Club {
    private String cname;          // 社团名称
    private String cid;           // 社团编号
    private String description;    // 社团描述
    private String category;       // 社团分类
    private String cpeople;        // 创建人（你注释写的是创建时间，这S里按变量名理解为创建人）
    private String cphoto;         // 社团图片路径

    // 社团名称的getter和setter方法
    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    // 社团编号的getter和setter方法
    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    // 社团描述的getter和setter方法
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // 社团分类的getter和setter方法
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // 创建人的getter和setter方法
    public String getCpeople() {
        return cpeople;
    }

    public void setCpeople(String cpeople) {
        this.cpeople = cpeople;
    }

    // 社团图片路径的getter和setter方法
    public String getCphoto() {
        return cphoto;
    }

    public void setCphoto(String cphoto) {
        this.cphoto = cphoto;
    }
}