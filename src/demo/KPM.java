package demo;

//Online Java Compiler
//Use this editor to write, compile and run your Java code online

class KPM {
 public static void main(String[] args) {
     String string="abdacdede";
     String pattern="de";
     System.out.println(kmpsearch(pattern,string));
     
 }
 static int kmpsearch(String pattern, String string ){
     int lp=pattern.length();
     int ls=string.length();
     int []tb=new int[lp];
     int j=0;
     int count=0;
     tb=prefix(pattern,lp,tb);
     int i=0;
     while (i<ls){
         if (pattern.charAt(j)==string.charAt(i)){
             j++;
             i++;
             }
             if (j==lp){
               System.out.println("found at index  " + (i-j));  
               j=tb[j-1];
               count++;
             }
             else if (i < ls && pattern.charAt(j)!=string.charAt(i)){
                 if (j!=0)
                     j=tb[j-1];
                 else
                 i=i+1;
             }
     }
     return count;
 }
 
 
            
  static int[] prefix(String pattren,int lp,int tb []){
     int j=0;
     int i=1;
     tb[0]=0;
     while (i<lp){
         if (pattren.charAt(j)== pattren.charAt(i)){
             j++;
             tb[i]=j;
             i++; 
         }
         else{
             if (j!=0){
                 j=tb[j-1];
             }
             else{
                 tb[i]=j;
                 i++;
             }
         }
     }
     return tb;
 }
}