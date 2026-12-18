package com.practice.temples.model;

import java.util.List;

public class Temple {
    private final int id;
    private final String name, deity, district, locality, address, history, significance, category;
    private final List<String> highlights;
    private final String referenceTitle, referenceUrl;

    public Temple(int id, String name, String deity, String district, String locality,
                  String address, String history, String significance, String category,
                  List<String> highlights, String referenceTitle, String referenceUrl) {
        this.id=id; this.name=name; this.deity=deity; this.district=district; this.locality=locality;
        this.address=address; this.history=history; this.significance=significance; this.category=category;
        this.highlights=List.copyOf(highlights); this.referenceTitle=referenceTitle; this.referenceUrl=referenceUrl;
    }
    public int getId(){return id;} public String getName(){return name;} public String getDeity(){return deity;}
    public String getDistrict(){return district;} public String getLocality(){return locality;}
    public String getAddress(){return address;} public String getHistory(){return history;}
    public String getSignificance(){return significance;} public String getCategory(){return category;}
    public List<String> getHighlights(){return highlights;} public String getReferenceTitle(){return referenceTitle;}
    public String getReferenceUrl(){return referenceUrl;}
    public String getMapUrl(){return "https://www.google.com/maps/search/?api=1&query="+
            address.replace(" ","+").replace(",","+");}
}
