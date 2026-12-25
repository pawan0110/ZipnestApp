package com.tcs.zipnest.entity;

/** Entity for table "category". */
public class Category {
    private Long id;
    private String name;
    private Short sortOrder;
    private Boolean isActive;

    public Category() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public Short getSortOrder() { return sortOrder; }
    public void setSortOrder(Short value) { this.sortOrder = value; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean value) { this.isActive = value; }

    @Override
    public String toString() {
        return "Category{id=" + id + "}";
    }
}
