/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;


public class Rooms {
    private int typeID;
    private String typeName;
    private int beds;
    private double costPerPerson;
    private String availability;
    
    public Rooms(int typeID, String typeName, int beds, double costPerPerson, String availability){
        this.typeID = typeID;
        this.typeName = typeName;
        this.beds = beds;
        this.costPerPerson = costPerPerson;
        this.availability = availability;
    }
    public int getTypeID(){
        return typeID;
    }
    public String getTypeName(){
        return typeName;
    }
    public int getBeds(){
        return beds;
    }
    public double getCostPerPerson(){
        return costPerPerson;
    }
    public String getAvailability() {
        return availability;
    }
    
    @Override
    public String toString(){
        return "Номер: " + typeID + ", Вид: " 
                + typeName + ", Брой легла: " + beds 
                + ", Цена на човек: " + costPerPerson 
                + ", Наличност: " + availability;
    }
}
