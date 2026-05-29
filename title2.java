class Lion{
    void eat(){
        System.out.println("Lion eats air");
    }
}
class Small extends Lion{
    void sleeps(){
        System.out.println("Small sleeps in the sun");
    }
}
class XXXXLsmall extends Lion{
    void writter (){
        System.out.println("XXXXLsmall writes a book");
    }
}
class title2{
    public static void main(String [] er){
        Small s= new Small();
        s.eat();
        s.sleeps();
        XXXXLsmall x= new XXXXLsmall();
        x.eat();
        x.writter();
    }
}