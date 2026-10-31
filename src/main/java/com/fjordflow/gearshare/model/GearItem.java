package com.fjordflow.gearshare.model;

public class GearItem {
    private Long id;
    private String category;
    private Condition condition;
    private boolean available;

    public GearItem(){}

    public GearItem(Long id, String category, Condition condition, boolean available){
        this.id = id;
        this.category = category;
        this.condition = condition;
        this.available = available;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {return category;}
    public void setCategory(String category) {this.category = category;}

    public Condition getCondition(){return condition;}
    public void setCondition(Condition condition){this.condition = condition;}

    public boolean isAvailable() {return available;}
    public void setAvailable(boolean available) {this.available = available;}


    @Override
    public String toString() {
        return "GearItem{id="+ id+", category='"+category+"', condition='"+condition+"', available='"+available+"'}";
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof GearItem other)) return false;
        return id != null &&  id.equals(other.id);
    }
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }

}



