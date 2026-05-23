import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;


/////////////////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
/////////////////////////////////// Soheil Nouhi Babajan \\\\\\\\\\\\\\\\\\\\\\
/////////////////////// Data Stracture and Algorithms project NO.1 \\\\\\\\\\\\
///////////////////////////////////// id: 4012023039 \\\\\\\\\\\\\\\\\\\\\\\\\\\
/////////////////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\


public class BigNum{
    ///////////////////////////////////////////////// initialazations
    private final int MaxLenght = 300;
     int length=0;
     int[] value = new int[MaxLenght];
     boolean sign=false;
     boolean realsign;
     
     /////////////////////////////////////////////////// Constructors
    public BigNum(){
        this(0);
    }
     public BigNum(String num){
        this.length=num.length();
        for (int i = 0 ; i < this.length ; i++) {
            switch (num.charAt(length-1-i)) {
                case '-':
                this.sign=true;
                this.realsign=true;
                this.length--;
                    break;
                case '0':
                this.value[i]=0;
                    break;
                case '1':
                this.value[i]=1;
                    break;
                case '2':
                this.value[i]=2;
                    break;
                case '3':
                this.value[i]=3;
                    break;
                case '4':
                this.value[i]=4;
                    break;
                case '5':
                this.value[i]=5;
                    break;
                case '6':
                this.value[i]=6;
                    break;
                case '7':
                this.value[i]=7;
                    break;
                case '8':
                this.value[i]=8;
                    break;
                case '9':
                this.value[i]=9;
                    break;
            }
        }
    }
    public BigNum(int num){
        this(Integer.toString(num));
    }
    public BigNum(int[] value){
         this.length=value.length;
         this.value=value;
    }
    public BigNum(int[] value,boolean sign){
         this.length=value.length;
         this.value=value;
         this.sign=sign;
    }
    public BigNum(BigNum copy){
         this.length=copy.length;
         this.value=copy.value;
         this.sign=copy.sign;
         this.realsign=copy.sign;
    }
    public BigNum(BigNum n,boolean sign){
         this.length=n.length;
         this.value=n.value;
         this.sign=sign;
    }
    ////////////////////////////////////////////// methods for int arrays (extras)
    public static void shiftL(int[]a,int b){
        for (int i = 0; i < b; i++)
         for (int j = 0; j < a.length-1; j++){
              a[j]=a[j+1];
              a[j+1]=0;
         }
    }
    public static void shiftR(int[]a,int b){
        for (int i = 0; i < b; i++)
         for (int j = a.length-1 ; j >=1; j--){
                a[j]=a[j-1];
                a[j-1]=0;
         }
    }
    public static void invert(int[]a){
        int tmp=0;
        for (int i = 0; i < a.length/2; i++) {
            tmp=a[i];
            a[i]=a[a.length-1-i];
            a[a.length-1-i]=tmp;
        }
    }
    public static boolean isArrayAllZero(int[] a){
        for (int i = 0; i < a.length; i++)
         if(a[i]!=0) return false;
        return true;
    }
    public static int[] mult(int[] a,int[] b){
        int l=Math.max(a.length,b.length);
        int[] mult= new int[2*l];
        int tmp=0,k=0;
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < a.length; j++) {
                tmp=b[i]*a[j];               
                mult[k]+=tmp;
                k++;
            }
            k=i+1;
        }
        k=0;
        for (int i = 0; i < mult.length-1; i++) {
            k=mult[i]/10;
            mult[i]%=10;
            mult[i+1]+=k;
        }
        return mult;
    }
    ////////////////////////////////////////////// addition 
    public BigNum add(BigNum n2){    
     int carry=0,tmp=0;
     int l=Math.max(this.length,n2.length);
     boolean isThisBigger = (this.length >= n2.length)? true : false;
     if(this.length==n2.length && this.value[this.length-1] < n2.value[n2.length-1])
    isThisBigger=false;
     // sign handeling---
     if(!this.sign){ 
       if(isThisBigger && n2.sign) { n2.sign=false; return new BigNum(this.sub(n2),false);}
       if(!isThisBigger && n2.sign){n2.sign=false; return new BigNum(n2.sub(this),true);}
       if(!isThisBigger && !n2.sign){ return new BigNum(n2.add(this),false);}
     }else{
       if(isThisBigger && n2.sign) {n2.sign=false; this.sign=false; return new BigNum(this.add(n2),true);}
       if(!isThisBigger && n2.sign){n2.sign=false; this.sign=false; return new BigNum(n2.add(this),true);}
       if(isThisBigger && !n2.sign){this.sign=false; return new BigNum(this.sub(n2),true);}
       if(!isThisBigger && !n2.sign){this.sign=false; return new BigNum(n2.sub(this),false);}
     }
     //-------------------

     int[] sum = new int[l+1];

     for(int i = 0; i < l ; i++){
         tmp = this.value[i] + n2.value[i] + sum[i];
         carry = tmp / 10;
         tmp = tmp % 10;
         sum[i]=tmp;
         sum[i+1]=carry;
        }
     this.sign=this.realsign;
     n2.sign=n2.realsign;
     return new BigNum(sum,this.sign);
    }
    //////////////////////////////////////////////// subtraction  
    public BigNum sub(BigNum n2){
     int tmp=0;
     int[] copyOfthisValue = this.value;
     int l=Math.max(this.length, n2.length);
    boolean isThisBigger = (this.length >= n2.length)? true : false;
    if(this.length==n2.length && this.value[this.length-1] < n2.value[n2.length-1])
    isThisBigger=false;
     // sign handeling---
    if(this.sign){
        if(isThisBigger && n2.sign) {n2.sign=false; this.sign=false; return new BigNum(this.sub(n2),true);}
        if(isThisBigger && !n2.sign) {this.sign=false; return new BigNum(this.add(n2),true);}
        if(!isThisBigger && n2.sign) {n2.sign=false; this.sign=false; return new BigNum(n2.sub(this),false);}
        if(!isThisBigger && !n2.sign) {this.sign=false; return new BigNum(n2.add(this),true);}
      }else{
        if(isThisBigger && n2.sign) {n2.sign=false; return new BigNum(this.add(n2),false);}
        if(!isThisBigger && n2.sign) {n2.sign=false; return new BigNum(n2.add(this),false);}
        if(!isThisBigger && !n2.sign){ return new BigNum(n2.sub(this),true);}
        }
     //------------------

     int[] sub = new int[l];
     for (int i = 0; i < l; i++) {
        tmp=copyOfthisValue[i]-n2.value[i];
        if(tmp<0){
            copyOfthisValue[i+1]--;
            copyOfthisValue[i]+=10;
            tmp=copyOfthisValue[i]-n2.value[i];
        }
        sub[i]=tmp;
     }
     this.sign=this.realsign;
     n2.sign=n2.realsign;
     return new BigNum(sub,this.sign);
    }
    ////////////////////////////////////////////////// multipication
    public BigNum mult(BigNum n2){
        int l=Math.max(this.length,n2.length);
        int[] mult= new int[2*l];
        int tmp=0,k=0;
        boolean s=false;

        if((this.sign && !n2.sign)||(!this.sign && n2.sign)) s=true;

        for (int i = 0; i < n2.length; i++) {
            for (int j = 0; j < this.length; j++) {
                tmp=n2.value[i]*this.value[j];               
                mult[k]+=tmp;
                k++;
            }
            k=i+1;
        }
        k=0;
        for (int i = 0; i < mult.length-1; i++) {
            k=mult[i]/10;
            mult[i]%=10;
            mult[i+1]+=k;
        }
        return new BigNum(mult,s);
    }
    public BigNum multByOneDigit(int n){
        return this.mult(new BigNum(n));
    }
    ////////////////////////////////////////////////// division
    public BigNum div(BigNum n2){
        int q=0,tmp=0,j=this.length-1,k=-1;
        int[] div= new int[this.length+5];
        boolean s=false;

        if((this.sign && !n2.sign)||(!this.sign && n2.sign)) s=true;

        if(this.length < n2.length) return new BigNum("0");

        for (int i = n2.length;i>=0; i--) {
            tmp*=10;
            tmp+=n2.value[i];
        }
        while(true){
            while (tmp>q) {
                k++;
                q*=10;
                if(j==-1)break;
                q+=this.value[j];
                j--;
            }
            div[k]=q/tmp;
            q%=tmp;
            if(j==-1) break;
        }
        invert(div);
        shiftL(div,5);
        return new BigNum(div,s);
    }
    ////////////////////////////////////////////////// power
    public BigNum pow(BigNum n2){
        int[] pow = new int[MaxLenght];
        int[] oddMult = new int[50];
        pow=this.value;        
        int expo=0,j=0;

        for (int i = n2.length-1; i >=0; i--){
            expo*=10;
            expo+=n2.value[i];
        }
        for (int i = expo; i >=2; i/=2) 
            if(i%2==1){i--; oddMult[j]=i; j++;};
        invert(oddMult);
        shiftL(oddMult, 50-j);
        j=0;
        for (int i = 2; i <= expo; i=i<<1 ) {
            pow=mult(pow,pow);
            if(i==oddMult[j]){pow=mult(pow,this.value); j++; i++;}
        }
        return new BigNum(pow);
    }
    ////////////////////////////////////////////////// shifts
    public BigNum shiftR(){
        shiftL(this.value,1);
        this.length--;
        return this;
    }
    public BigNum shiftL(){
        shiftR(this.value,1);
        this.length++;
        return this;
    }
    public BigNum shiftL(int l){
        shiftR(this.value,l);
        this.length+=l;
        return this;
    }
    public BigNum shiftR(int l){
        shiftL(this.value, l);
        this.length-=l;
        return this;
    }
    ////////////////////////////////////////////////// increase and decrease
    public BigNum inc(){
    this.set(this.add(new BigNum(1)));
    return this;
    }
    public BigNum dec(){
    this.set(this.sub(new BigNum(1)));
    return this;      
    }
    ////////////////////////////////////////////////// print
    public void printSvalue(){
        int i=this.length-1;
        if (this.sign) System.out.print("-");
        while (this.value[i]==0){
            if(i==0){
                System.out.println("0");
                return;
            }
            i--;
        }
        for (int j=i;j>=0;j--) {
             System.out.print(this.value[j]);
        }
        System.out.println();
    }
    ///////////////////////////////////////////// set method (extra)
    public void set(BigNum copy){
         this.length=copy.length;
         this.value=copy.value;
         this.sign=copy.sign;
         this.realsign=copy.sign;
    }
    //////////////////  main \\\\\\\\\\\\\\\\\\\\
    public static void main(String[] args){
        BigNum a = new BigNum("99999999999999999999999");
        BigNum b = new BigNum("2");
    //   a.add(b).printSvalue();              // add
    //     a.sub(b).printSvalue();              // subtract
    //     a.mult(b).printSvalue();             //multipication
         a.div(b).mult(b).printSvalue();              // divition
    //   a.pow(b).printSvalue();               // power (too slow for big numbers)
    //    a.shiftL().printSvalue();             // one leftshift
    //    a.shiftL(3).printSvalue();            // n leftshift
    //    a.shiftR().printSvalue();             // one rightshift
    //    a.shiftR(3).printSvalue();            // n rightshift
    //    a.inc().printSvalue();                // increament by one   
    //    a.dec().printSvalue();                // decrement by one
    //    a.multByOneDigit(9).printSvalue();    // multipication by one digit number
    }
}