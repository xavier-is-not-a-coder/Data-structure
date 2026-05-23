import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import java.util.Stack;
import javax.swing.Timer;

/////////////////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
/////////////////////////////////// Soheil Nouhi Babajan \\\\\\\\\\\\\\\\\\\\\\
/////////////////////// Data Stracture and Algorithms project NO.2 \\\\\\\\\\\\
///////////////////////////////////// id: 4012023039 \\\\\\\\\\\\\\\\\\\\\\\\\\\
/////////////////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

public class Polynomial extends JPanel implements ActionListener{
    /////////////////////// initialization
    static final int wScreen=512;
    static final int hScreen=512;
    static final int centerV=300; 
    static final int  Delay=10;
    static  int axisD=700;
    static  int dotSize=10;
    static int numberOfdots=30000;
    static int xintercept=0,yintercept=0;
    static double magnifier=32;
    static double resolution=0.01;
    static boolean flag=false;
    Timer timer;
    Stack<Character> s = new Stack<Character>();
    Stack<Object> exp = new Stack<Object>();
    String postfix = new String();
    
    //String input ="((999-2.5*3+9*21)/(3^2-1))*2";
    //String input="2^2^2^2";
    String input ="sin(x)";
    /////////////////////// constructor
    Polynomial(){
        if(input.contains("x"))flag=true;
        s.push(' ');
        inToPo();
        if(flag){
        System.out.println("postfix expression : "+ postfix);
        start();
        }else{
        System.out.println("postfix expression : "+ postfix);
        System.out.println("the answer : "+Pcalculate());
        }
    }
    public void start(){
        this.setPreferredSize(new Dimension(wScreen,hScreen));
        this.setBackground(new Color(230,230,230));
        this.setFocusable(true);
        this.addKeyListener(new MykeyAdapter());
        timer = new Timer(Delay,this);
        timer.start();
    }
    /////////////////////// is number
    public boolean isNumber(char c){
        switch (c) {
            case '0':
                return true;
            case '1':
                return true;
            case '2':
                return true;
            case '3':
                return true;
            case '4':
                return true;
            case '5':
                return true;
            case '6':
                return true;
            case '7':
                return true;
            case '8':
                return true;
            case '9':
                return true;
        }
        return false;
    }
    //////////////////////// infix to postfix
    public void inToPo(){
        for (int i = 0; i < input.length(); i++) {
            char c=input.charAt(i);
            char p=s.peek();
            double k=0,d=0;
            boolean  sflag=false;
            int fl=0;
            switch (c) {
                case ')':
                while (p!='('){
                    exp.add(s.pop());
                    p=s.peek();
                }
                    s.pop();
                    break;

                case '(':
                    s.push(c);
                 if (input.charAt(i+1)=='-'){
                    s.push('~');
                    i++;
                 }
                    break;
            
                case '^':
                if(p=='^')
                while(s.peek()=='^')
                exp.add(s.pop());
                
                s.push(c);
                    break;

                case '*':
                if(p=='^' || p=='*' || p=='/')
                while(s.peek()=='^' || s.peek()=='*' || s.peek()=='/')
                exp.add(s.pop());
                
                s.push(c);
                break;

                case '/':
                if(p=='^' || p=='*' || p=='/')
                while(s.peek()=='^' || s.peek()=='*' || s.peek()=='/')
                exp.add(s.pop());
                
                s.push(c);
                    break;

                case '+':
                if(p=='^' || p=='*' || p=='/' || p=='+' || p=='-')
                while(s.peek()=='^' || s.peek()=='*' || s.peek()=='/' || s.peek()=='+' || s.peek()=='-')
                exp.add(s.pop());
                 
                s.push(c);
                    break;

                case '-':
                 if(p=='^' || p=='*' || p=='/' || p=='+' || p=='-')
                 while(s.peek()=='^' || s.peek()=='*' || s.peek()=='/' || s.peek()=='+' || s.peek()=='-')
                 exp.add(s.pop());
                 
                 s.push(c);
                   break;
                
                default:    
                /// number handeling
                if(isNumber(input.charAt(i))){
                    k=Character.getNumericValue(input.charAt(i));    
                    if(i+1<input.length() && isNumber(input.charAt(i+1))){
                        i++;
                        while (i+1<=input.length() && isNumber(input.charAt(i))) {
                            k*=10;
                            k+=Character.getNumericValue(input.charAt(i));
                            i++;
                        }
                        i--;
                    }  
                    if(i+1<input.length() && input.charAt(i+1)=='.'){
                        i+=2;
                        fl=i;
                        while (i+1<=input.length() && isNumber(input.charAt(i))) {
                            d*=10;
                            d+=Character.getNumericValue(input.charAt(i));
                            i++;
                        }
                        fl=i-fl;
                        i--;
                        d/=Math.pow(10, fl);
                        k=k+d;
                    }
                if(s.peek().equals('~')){s.pop(); k*=-1;}
                exp.add(k);
                break;
            }else{
                    /// char handeling
                    switch (c) {
                        case 'x':
                            exp.add("x");
                            break;
                        case 's':
                            exp.add("sin");
                            i+=5;
                            break;
                        case 'c':
                            exp.add("cos");
                            i+=5;
                            break;
                        case 't':
                            exp.add("tan");
                            i+=5;
                            break;
                    }
                    if(s.peek().equals('~')){
                        s.pop();
                        exp.add("-"+(String)exp.pop()); 
                    }
                }
                
            }

        }
       while (s.peek()!=' ')
         exp.add(s.pop());       
         
        postfix=exp.toString();
        postfix=postfix.replace(",", "")
        .replace("[","")
        .replace("]", "");
    }
    ///////////////////////////////// postfix calculator
    public Object Pcalculate(){
        double a=0,b=0,c=0;
        int i = exp.size()-3;
         while( i>= 0 ) {
            if( exp.elementAt(i+2) instanceof Character && exp.elementAt(i) instanceof Double &&
            exp.elementAt(i+1) instanceof Double){
                a=(double)exp.elementAt(i);
                b=(double)exp.elementAt(i);
                
                switch ((char)exp.elementAt(i+2)){
                        case '+':
                        c=a+b;
                        break;
                        case '-':
                        c=a-b;
                        break;
                        case '/':
                        c=a/b;
                        break;
                        case '*':
                        c=a*b;
                        break;
                        case '^':
                        c=Math.pow(a, b);
                        break;
                    }
                    //System.out.println(a+"   "+(char)exp.elementAt(i+2)+"    "+b+"  =  "+c);
                    exp.remove(i);
                    exp.remove(i);
                    exp.set(i, c);
                    i=exp.size()-2;
            }
            i--;
        }
        return exp.elementAt(0);
    }
    ///////////////////////////////// calculating y
    public double Pcalculate(double x){
        Stack<Object> e =new Stack<Object>();
        for (Object obj : exp) {
            e.add(obj);
        }
        double a=0,b=0,c=0;
        int i = e.size()-3;
        for (int j = 0; j < e.size(); j++) {
            if(e.elementAt(j) instanceof String){
            switch ((String)e.elementAt(j)) {
                        case "sin":
                            e.set(j,Math.sin(x));
                            break;
                        case "cos":
                            e.set(j,Math.cos(x));
                            break;
                        case "tan":
                            e.set(j,Math.tan(x));
                            break;
                        case "x":
                            e.set(j, x);
                            break;
                        case "-sin":
                            e.set(j,-Math.sin(x));
                            break;
                        case "-cos":
                            e.set(j,-Math.cos(x));
                            break;
                        case "-tan":
                            e.set(j,-Math.tan(x));
                            break;
                        case "-x":
                            e.set(j, -x);
                            break;
                    }
            }
        }
         while( i>= 0 ) {
            if (e.elementAt(i+2) instanceof 
                        break;
                        case '-':
                        c=a-b;
                        break;
                        case '/':
                        c=a/b;
                        break;
                        case '*':
                        c=a*b;
                        break;
                        case '^':
                        c=Math.pow(a, b);
                        break;
                    }
                    e.remove(i);
                    e.remove(i);
                    e.set(i, c);
                    i=e.size()-2;
                }
                i--;
            }
        return (double)e.elementAt(0);
    }
    ///////////////////////////////// dot on screen
    public int onScreenY(double dy){
       return (int)(-dy * magnifier)  + wScreen/2+yintercept;
    }
    public int onScreenX(double dx){
        return (int)(dx * magnifier )  + hScreen/2+xintercept;
    }
    /////////////////////// graphics
   @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    //////////////////////////////////////////// draw
    public void draw(Graphics g){

        Graphics2D g2d = (Graphics2D) g;
        float lineWidth = 2f;
        BasicStroke stroke = new BasicStroke(lineWidth);
        g2d.setStroke(stroke);
        /////// draw grid
        g.setColor(new Color(242,242,242));
        for (int i = hScreen+512 ; i >= -512; i-=1*(int)magnifier){
        g.drawLine(0+xintercept-(axisD*(int)magnifier), i+yintercept,hScreen+xintercept+(axisD*(int)magnifier),i+yintercept);
        g.drawLine( i+xintercept,0+yintercept-(axisD*(int)magnifier),i+xintercept,hScreen+yintercept+(axisD*(int)magnifier));
        }
        //////// draw x y axis
        g.setColor(new Color(180,180,180));
        g.drawLine(0+xintercept-(axisD*(int)magnifier), hScreen/2+yintercept,hScreen+xintercept+(axisD*(int)magnifier),wScreen/2+yintercept);
        g.drawLine( hScreen/2+xintercept,0+yintercept-(axisD*(int)magnifier),wScreen/2+xintercept,hScreen+yintercept+(axisD*(int)magnifier));

        ///////// draw function
        g.setColor(new Color(103, 167, 227));
        double xp=0,xm=0;
        for (double i = 0; i < numberOfdots; i++) {

         g.drawLine(
            onScreenX(xp)              ,
            onScreenY(Pcalculate(xp))    ,
            onScreenX(xp+resolution)        ,
            onScreenY(Pcalculate(xp+resolution))
            );
         g.drawLine(
            onScreenX(xm)              ,
            onScreenY(Pcalculate(xm))    ,
            onScreenX(xm-resolution)        ,
            onScreenY(Pcalculate(xm-resolution))
            );
        xp+=resolution;
        xm-=resolution;
        }
    }
    /////////////////////// actionPerformed
    @Override
    public void actionPerformed(ActionEvent e) {
         repaint();
    }
    class MykeyAdapter extends KeyAdapter{
        @Override
        public void keyPressed(KeyEvent e){
            switch(e.getKeyCode()){
                case KeyEvent.VK_D:
                if(magnifier*2 > 1000)break;
                magnifier*=2;
                    break;
                case KeyEvent.VK_A:
                if(magnifier/2 <= 2)break;
                 magnifier/=2;
                    break;
                case KeyEvent.VK_RIGHT:
                    xintercept-=10;
                    axisD-=20;
                    break;
                case KeyEvent.VK_LEFT:
                    xintercept+=10;
                    axisD+=20;
                    break;
                case KeyEvent.VK_DOWN:
                    yintercept-=10;
                    axisD+=20;
                    break;
                case KeyEvent.VK_UP:
                    yintercept+=10;
                    axisD-=10;
                    break;
                case KeyEvent.VK_SPACE:
                    xintercept=0;
                    yintercept=0;
                    magnifier=32;
                    axisD=700;
                    break;
                    
            }
        }
    }
}