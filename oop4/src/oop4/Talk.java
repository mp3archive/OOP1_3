package oop4;

public class Talk {

    private String name;

    void warten(){
        System.out.println("Warten");
    }

    public Talk(String name){

        this.name = name;
    }

    @Override
    public String toString() {
        return "Talk:" + name;
    }
    public String getName(){

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

