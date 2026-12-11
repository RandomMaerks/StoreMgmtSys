/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StoreMgmtSys;

/**
 *
 * @author Admin
 */
public class ducduc {
    String name;
    String id;
    int age;
    public ducduc() {
        this.name = "";
        this.id = "";
        this.age = 0;
    }
    public ducduc(String name, String id, int age){
        this.name = name;
        this.id = id;
        this.age = age;
    }
    
    public void display() {
        System.out.println(name + ", id: " + id + ", age: " + age);
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void getDucđuc(int id){
        System.out.println();
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
}
