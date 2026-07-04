package com.smartshop.entity;

public class Category {
    private Integer id;
    private String code;
    private String name;
    private String descp;
    private Integer productCount;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescp() { return descp; }
    public void setDescp(String descp) { this.descp = descp; }

    public Integer getProductCount() { return productCount; }
    public void setProductCount(Integer productCount) { this.productCount = productCount; }
}
