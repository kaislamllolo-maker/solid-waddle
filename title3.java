class Mamals{
    void life(){
        System.out.println("Mamals have life");
    }
}
class Ash extends Mamals{
    void fights(){
        System.out.println("Ash fights for pikachu and himself");
    }
}
class Human extends Mamals{
    void works(){
        System.out.println("Humans work for wealth and money and for their family and for their future and for their children and for their favourite pokemon charecter and for their friends and for their love and for their happiness and for their future and for their children and for their favourite pokemon charecter and for their friends and for their love and for their happiness ");
    }
}
class title3{
    public static void main(String [] er){
        Ash a= new Ash();
        a.life();
        a.fights();
        a.works();
    }
}