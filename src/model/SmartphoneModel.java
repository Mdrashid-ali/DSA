/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mdras
 */
public class SmartphoneModel {
    private String modelCode;
    private String modelName;
    private String brandName;
    private int ramSize;
    private int memory;
    private double price;
    
    public SmartphoneModel(String modelCode, String modelName, String brandName,
            int ramSize, int memory, double price){
        this.modelCode = modelCode;
        this.modelName = modelName;
        this.brandName = brandName;
        this.ramSize = ramSize;
        this.memory = memory;
        this.price = price;
    }
    
    public String getModelCode(){
        return modelCode;
    }
    
    public void setModelCode(String modelCode){
        this.modelCode = modelCode;
    }
    
    public String getModelName(){
        return modelName;
    }
    
    public void setModelName(String modelName){
        this.modelName = modelName;
    }
    
    public String getBrandName(){
        return brandName;
    }
    
    public void setBrandName(String brandName){
        this.brandName = brandName;
    }
    
    public int getRamSize(){
        return ramSize;
    }
    
    public void setRamSize(int ramSize){
        this.ramSize = ramSize;
    }
    
    public int getMemory(){
        return memory;
    }
    
    public void setMemory(int memory){
        this.memory = memory;
    }
    
    public double getPrice(){
        return price;
    }
    
    public void setPrice(double price){
        this.price = price;
    }
    
    @Override
    public String toString() {
        return "Model Code: " + modelCode +
                "\nBrand: " + brandName +
                "\nModel: " + modelName +
                "\nRAM: " + ramSize + "GB" +
                "\nStorage: " + memory + "GB" +
                "\nPrice: Rs" + price + "\n";
    }
}
