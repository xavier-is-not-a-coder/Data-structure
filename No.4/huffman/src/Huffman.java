import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Huffman{
   public Huffman(){

   }
String[] CompChart ;
int i=0;
byte zerosAddedAtTheEnd =0;
/////////////////////////////////////////////////////// start should have been call
   public String start(String file){
    String result="";
        if (file.contains(".txt")) {
            Hnode h=huffmantree(file);
            System.out.println(h.str+"   "+h.repetition);
            makeCompChart(h);
            compress(h,file);
            result = file+" has been compressed succesfully!";   
        }else
        if (file.contains(".cmp")) {
            decompress(file);
            result = file+" has been decompressed succesfully!";
        }
        else{
            System.out.println("File format doesn't support!");
            result = "File format doesn't support";
        }
        return result;
    }
///////////////////////////////////////////////////// helper methods for huffmantree
    public void updateList(ArrayList<Hnode> list,String str){
        for (Hnode h : list) {
            if (h.str.equals(str)){ h.repetition++; return; }
        }
        list.add(new Hnode(1,str));
    }

    public String findCharCode(String[] CompChart,String ch){
        for (int i = 0; i < CompChart.length; i+=2) {
            if (CompChart[i].equals(ch)) return CompChart[i+1];
        }
        return null;
    }

    public String findBinChar(String[] CompChart,String bin){
        for (int i = 1; i < CompChart.length; i+=2) {
            if (CompChart[i].equals(bin)) return CompChart[i-1];
        }
        return null;
    }

    public void postOrder(Hnode root, String bin){
            if (root.left == null && root.right == null  ) {
                if (i >= CompChart.length)
                    return;
                this.CompChart[i]=root.str;
                this.CompChart[i+1]=bin;
                i+=2;
                return;
            }
            postOrder(root.left,bin+"0");
            postOrder(root.right,bin+"1");
    }

    public boolean isHexNumber(char a){
        if (a=='0' ||a=='1' ||a=='2' ||a=='3' ||a=='4' ||a=='5' 
        ||a=='6' ||a=='7' ||a=='8' ||a=='9'||a=='a' ||a=='b'
        ||a=='c' ||a=='d'||a=='e' ||a=='f' ) {
            return true;
        }else
        return false;
    }

//////////////////////////////////////////////////// make comprision chart
    public void makeCompChart(Hnode h){
        int l=h.str.length();
        if (h.str.contains("/n")) l--;
        CompChart = new String[(l-((l-1)/2))*2];
        // here we iterate huffmantree for each element in root
        // with postOrder iteration O(n)
            postOrder(h,"");
        System.out.println( Arrays.toString(CompChart));
        System.out.println("CompChart has been generated!");
        //System.out.println(Arrays.toString(CompChart));
    }

////////////////////////////////////////////////// make huffmantree
    public Hnode huffmantree(String file){

        // initialization for list (list of char and their repetitions ) with Hnode
        ArrayList<Hnode> list = new ArrayList<>();

        try {
            // reading file
            File myObj = new File(file);
            Scanner myReader = new Scanner(myObj);

            while (myReader.hasNextLine()) {
                // here is count the repetition and add them to arraylist
                String data = myReader.nextLine();
             for (int i = 0; i < data.length(); i++)
                    updateList(list,""+data.charAt(i));            
                if(myReader.hasNext())
                    updateList(list, "/n");
            }
            myReader.close();
        }catch (FileNotFoundException e) {
            System.out.println("An error occurred!");
            e.printStackTrace();
        }
         // here is huffmantree made
         while (list.size()>1){
            // sort arraylist with comparator (it uses merge sort)
            Collections.sort(list , new Comparator<Hnode>(){
                public int compare(Hnode h1,Hnode h2) {
                    return h1.repetition - h2.repetition;
                }
            });
            // remove first two Hnode and create added Hnode 
            list.add(new Hnode(list.remove(0),list.remove(0)));
        }
        // here we have left with root of the huffmantree in the list
      return list.get(0);
    }

////////////////////////////////////////////////////// compression
    public void compress(Hnode h,String file){
        try {
            String bin="";
            String prebin="";
            // reading file
            File myObj = new File(file);
            Scanner myReader = new Scanner(myObj);
            FileWriter myWriter = new FileWriter(file.replace(".txt",".cmp"));

            // compress compchart and write it into file 
            for (int i = 0; i < CompChart.length-1; i+=2) {
                myWriter.write(CompChart[i]);
                // if it starts with 0 then inverse it ands add - before it
                String singleComp="";
                boolean sign=false;
                if (CompChart[i+1].charAt(0)=='0') {
                    sign=true;
                    for (int j = 0; j < CompChart[i+1].length(); j++) {
                        if (CompChart[i+1].charAt(j)=='0')
                            singleComp+='1';
                        else
                            singleComp+='0';
                    }
                }else{
                    singleComp=CompChart[i+1];
                    sign=false;
                }
                if (sign)
                myWriter.write('-'+ new BigInteger(singleComp, 2).toString(16)+' ');
                else
                myWriter.write(new BigInteger(singleComp, 2).toString(16)+' ');
            }
             myWriter.write("\n");
            
            // read from original txt and make a compressed file
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();

                System.out.println();
                System.out.println(data);
                // find char code(binary code) in compchart for each char its read 
                // then added to the bin string
                for(int i = 0 ; i < data.length() ; i++)
                    bin+=findCharCode(CompChart, ""+data.charAt(i));
                    if(findCharCode(CompChart,"/n") != null)
                    bin+=findCharCode(CompChart, "/n");
                    
                    System.out.println(bin + " bin code"+bin.length());
                byte out = 0;
                if(bin.length() >= 7){
                    
                    int bitCount = 0;
                    // Compressing and packing bits into bytes
                    for (int i = 0; i < bin.length(); i++) {
                        out = (byte) (out << 1 | (bin.charAt(i) - '0')); // Shift left and set the least significant bit
                        bitCount++;
                        System.out.println( bitCount + " < bit count  out >"+ out);
                        if (bitCount == 7 ) {
                            System.out.println(Integer.toBinaryString(out) + "  <---this written to the file.cmp ");
                            myWriter.write((char)out); // Write the byte to the output stream
                            out = 0; // Reset to prepare for the next byte
                            bitCount = 0;
                            prebin="";
                        }
                        
                        if (i == bin.length() - 1 && bitCount < 7 ){
                            for (int j = bin.length() - bitCount ; j < bin.length() ; j++) {
                                prebin+=bin.charAt(j);
                            }
                            System.out.println(prebin + " initializing bin (prebin)");
                        }
                        
                    }
                    bin=prebin;
                    if (!myReader.hasNext() && !bin.isEmpty()) {
                        zerosAddedAtTheEnd =(byte)(7 - bin.length());
                        out=Byte.parseByte(bin, 2);
                        for (int i = 0; i < zerosAddedAtTheEnd; i++)
                            out<<=1;
                        System.out.println(Integer.toBinaryString(out)+" last one");
                        myWriter.write((char)out);
                    }
                }
            }
            myWriter.write(" "+zerosAddedAtTheEnd);
            myReader.close();
            myWriter.close();
            System.out.println("File has been compressed succesfully!");
        }catch (Exception e) {
            System.out.println("An error occurred at compression time!");
            e.printStackTrace();
        }
    }
////////////////////////////////////////////////////// decompression
public void decompress(String file){
    try {
        // reading file
        File myObj = new File(file);
        Scanner myReader = new Scanner(myObj);
        FileWriter myWriter = new FileWriter(file.replace(".cmp","@.txt"));

        // making compchart from reading first line of cmp file
        String rawChart=myReader.nextLine();
        ArrayList<String> complist = new ArrayList<String>();

        for(int i = 0 ; i < rawChart.length() ; i++) {
            boolean sign=false;
            String temp="";

            // handeling (/n) case
            if (rawChart.charAt(i)=='/' && rawChart.charAt(i+1)=='n') {
                
                complist.add("/n");
                i+=2;
                if (rawChart.charAt(i)=='-'){
                    sign=true;
                    i++;
                }
                while (i<rawChart.length() && isHexNumber(rawChart.charAt(i))) {
                    temp+=rawChart.charAt(i);
                    i++;
                }
                String binTemp = new BigInteger(temp, 16).toString(2);

                if (sign) {
                    String notbinTemp="";
                    for (int j = 0; j < binTemp.length(); j++) {
                        if (binTemp.charAt(j)=='0')
                            notbinTemp+='1';
                        else
                            notbinTemp+='0';
                    }
                    complist.add(notbinTemp);   
                }else
                    complist.add(binTemp);
                    sign=false;
                    continue;
                }
            // end of handeling (/n)
            
            complist.add(rawChart.charAt(i)+"");
            i++;
            if (rawChart.charAt(i)=='-'){
                sign=true;
                i++;
            }
            while (i<rawChart.length() && isHexNumber(rawChart.charAt(i))) {
                temp+=rawChart.charAt(i);
                i++;
            }
            String binTemp = new BigInteger(temp, 16).toString(2);

            if (sign) {
                String notbinTemp="";
                for (int j = 0; j < binTemp.length(); j++) {
                    if (binTemp.charAt(j)=='0')
                        notbinTemp+='1';
                    else
                        notbinTemp+='0';
                }
                complist.add(notbinTemp);   
            }else
                complist.add(binTemp);
        }
        CompChart = new String[complist.size()];
        for (int i = 0; i < CompChart.length; i++) {
            CompChart[i]=complist.get(i);
        }
        System.out.println(Arrays.toString(CompChart));
        //now we have our CompChart String[]
        //after that we read each charecter in comp form and put responding main character

        String searchable="";

        while (myReader.hasNextLine()) {
            // reading a line
             String data = myReader.nextLine();
            // System.out.println(data +"  <-- this is data in each line of cmp file");
            String bin="";
            boolean readZerosAtTheEnd =false;

            for(int i = 0 ; i < data.length() ; i++){ // for each comp char

                if (i == data.length()-3 && !myReader.hasNext() ){
                    zerosAddedAtTheEnd=(byte)Character.getNumericValue(data.charAt(i+2));
                    readZerosAtTheEnd = true;
                    //System.out.println("read zero : "+zerosAddedAtTheEnd);
                }

                bin=Integer.toBinaryString((int)data.charAt(i));
                System.out.println(bin + " bin before changing");                
                int binlen=bin.length();
                if (binlen < 7) 
                    for (int j = 0; j < 7-binlen; j++) 
                        bin="0"+bin;
                
                System.out.println();
                System.out.println(bin +"    "+data.charAt(i)+"  <-- bin code of "+i+" th char in line");
                String out="";
                
                if (readZerosAtTheEnd) {
                binlen=bin.length()-zerosAddedAtTheEnd;
                i+=2;    
                }else
                binlen=bin.length();

                for (int j = 0; j < binlen ; j++) {

                    searchable+=bin.charAt(j);
                    System.out.println(searchable  + "  <- searchable now");
                    out=findBinChar(CompChart, searchable);
                    
                    if (out == null) {
                       // System.out.println(" changing");
                        continue;
                    }else{
                        if (out.equals("/n"))
                            out="\n";

                        myWriter.write(out);
                        System.out.println("             has been written to @file   ---> "+out);
                        searchable="";
                    }
                }
            }
        }
        myReader.close();
        myWriter.close();
        System.out.println("File has been decompressed succesfully!");
    }catch (Exception e) {
        System.out.println("An error occurred at decompression time!");
        e.printStackTrace();
    }
}
    public static void main(String[] args) {
        //new Huffman().start("xxx.txt");
        //new Huffman().start("xxx.cmp");
        try {
            File f = new File("char13.txt");
            BufferedWriter fw = new BufferedWriter(new FileWriter("char13.txt"));
            BufferedReader fr = new BufferedReader(new FileReader("char13.txt"));
            
            fw.write("jjjjj");
            fw.write((char)13);
            fw.write("jjjjj");
            fw.close();

            String line;

            while ((line = fr.readLine()) != null) {
                System.out.println(line);
                // Handle the carriage return
                if (line.contains("\r")) {
                    System.out.println("Carriage return found in the line: " + line);
                }
            }
            fr.close();
           
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

}
