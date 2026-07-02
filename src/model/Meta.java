package model;

public class Meta {
    private double meta;
    
    public Meta(double meta) {
        this.meta=meta;
    }

    public double getMeta() {
        return meta;
    }

    public void setMeta(double meta) {
        this.meta = meta;
    }

    @Override
    public String toString() {
        return "Meta{" + "meta=" + meta + '}';
    }
    
    
}
