class Clas {
    void ads(){
        System.out.println("have a animal");
    }

    void show(){
        System.out.println("animal show");
    }
}

class dog extends Clas {
    void show1(){
        System.out.println("have a dog");
    }
}

class demo{
    public static void main(String[] args){
        Clas obj = new dog();
        obj.show();   // ✔ will call dog's show()
    }
}


