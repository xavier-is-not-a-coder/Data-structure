  //////////////////////////// Hnode class
  public class Hnode{
    int repetition=0;
    String str;
    Hnode left,right;

    Hnode(){
        this.str=new String();
    }
    Hnode(String str){
        this.str=str;
    }
    Hnode(int repetition,String str){
        this.repetition=repetition;
        this.str=str;
    }
    Hnode(Hnode h1,Hnode h2){
        this.left=h1;
        this.right=h2;
        this.repetition=h1.repetition+h2.repetition;
        this.str=h1.str+" "+h2.str;
    }
}