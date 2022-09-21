/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ufps.negocio;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Font;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ufps.modelo.Proceso;
import ufps.util.varios.ArchivoLeerURL;

/**
 *
 * @author madarme
 */
public class Simulador {
 
    private Proceso cadena_procesos[];
    
    
    //ArrayList<String> cadenas=new ArrayList();
    ArrayList<String> cadenas=new ArrayList();
    ArrayList<Proceso> listaOb=new ArrayList();//LA LISTA DE CARGAR
    ArrayList<Proceso> listaObjetos=new ArrayList();//LA LISTA DE PROCESAR
    int maxColu = 0;
    int filFin = 0;
    int colFin = 0;
    ArrayList<Proceso> listaEnviar=new ArrayList();//LA LISTA DE PROCESAR
    String resultadoProceso = "";
    
    
    public String cargarURL(String enlace){      
        String listaProcesos = "";
        //String procesos;
        //String enlacee="https://madarme.co/persistencia/process.txt";
        String url= enlace;
        String comp= "R";
        ArchivoLeerURL file=new ArchivoLeerURL(url);
        Object v[]=file.leerArchivo();
        short i=0;
        /**
         * FOR QUE RECIBE LOS PROCESOS Y CREA LISTA DE PROCESOS
         */
        for(Object datos:v){
            //System.out.println("Línea "+(i++)+":"+datos.toString());
            cadenas.add(datos.toString());             
        }
        
        /**
         * FOR QUE CONVIRTE LOS PROCESOS EN OBJETOS
         */
        for( int z=0;z<cadenas.size();z++) {
            //Proceso proceso = new Proceso(j,cadenas.toString());
            Proceso proceso = new Proceso();
            proceso.setId_proceso(z);             
            proceso.setCadena_ejecucion(cadenas.get(z));
                    //System.out.println(z+" "+cadenas.get(z));
            listaOb.add(proceso);
                    //System.out.println(listaOb);
        }
        
//listaEnviar = listaOb;
        
        /**
         * FOR QUE REVISA EL CONTENIDO DE LOS PROCESOS
         */        
        for( int j=0;j<listaOb.size();j++) {
            String s = listaOb.get(j).getCadena_ejecucion();
            String[] strArr = s.split(""); //Splitting string into individual characters
            ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));
            int tamanio = lista.size();
            for( int x=0 ;x < tamanio;x++) {
                if(x == 0 ){
                    if(lista.get(x).equals(comp) == false ){
                        System.out.println(lista.get(x) + "R "+ x);
                        return "ERROR el proceso "+j+" no cumple con los requicitos";
                    }
                }
                if(x == (tamanio-1) ){
                    if(lista.get(x).equals(comp) == false ){
                        System.out.println(lista.get(x) + "R");
                        return "ERROR el proceso "+j+" no cumple con los requicitos";
                    }
                }                
            }
            listaProcesos=listaProcesos+"P"+j+"=>"+" "+s+"\n";
            System.out.println(listaProcesos);

        }
            //listaEnviar= listaOb;
            System.out.println(listaEnviar.toString());
        return "Los procesos han sido cargados con exito, con la siguiente informacion: "+"\n"
                + listaProcesos+"\n"
                ;
    }    
    
//////////////////////////////////////////////////////////////////////////////////////////////    
    
    /**
     * METODO DEL BOTON PROCESAR
     * @return 
     */
    public String procesarURL(){      
                        System.out.println("inicio procesar ");
                        System.out.println("    ");
        listaObjetos=listaOb;
        //listaEnviar=listaOb;
        //System.out.println(listaObjetos.toString());
        //System.out.println(listaOb.toString());
        //System.out.println(listaEnviar.toString());
        //String resultadoProceso = "";
             
        /**
         * FOR QUE REVISA EL CONTENIDO DE LOS PROCESOS DE FORMA UNIPROGRAMACION
         */   
        System.out.println("PARTE UNIPROGRAMACION");
        int arrayR[];
        arrayR = new int[listaObjetos.size()];
        int arrayI[];
        arrayI = new int[listaObjetos.size()];
        float cont1 = 0;
        float cont2 = 0;
        int cont3 = 0;
        float porcen1 = 0;
                
            
        for( int j=0;j<listaObjetos.size();j++) {
                        //System.out.println("for de objetos "+listaObjetos.get(j).getCadena_ejecucion());
            int cantR = 0;
            int cantI = 0;  
                            //System.out.println(cadenas.get(j));
            String s = listaObjetos.get(j).getCadena_ejecucion();
                            //System.out.println("este es "+s);
            String[] strArr = s.split(""); //Splitting string into individual characters
            ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));
            int tamanio = lista.size();
            for( int x=0 ;x < tamanio;x++) {
                if(lista.get(x).equals("R") == true ){
                    cantR=cantR+1;
                }else{
                    cantI=cantI+1;
                }           
            }
            arrayR[j]=cantR;
            arrayI[j]=cantI;
        }
        
        resultadoProceso= resultadoProceso + "%CPU Uniprogramming: (";
        for(int i=0;i<arrayR.length;i++){
            if(i < (arrayR.length-1)){
                resultadoProceso= resultadoProceso + arrayR[i]+"+";
            }else{
                resultadoProceso= resultadoProceso + arrayR[i]+") / "; 
            }            
            cont1 = cont1 + arrayR[i];
        }
        cont2 = cont2 + cont1;
        resultadoProceso= resultadoProceso + "((";
        for(int i=0;i<arrayR.length;i++){
            resultadoProceso= resultadoProceso + arrayR[i]+"+";   
        }        
        for(int i=0;i<arrayI.length;i++){
            if(i < (arrayI.length-1)){
                resultadoProceso= resultadoProceso + arrayI[i]+"+";
            }else{
                resultadoProceso= resultadoProceso + arrayI[i]+") = "; 
            }   
            cont2 = cont2 + arrayI[i];
        }        
        cont3 = (int) cont2;
        maxColu = cont3;
        porcen1 = (cont1/cont2)*100;
        resultadoProceso= resultadoProceso + "("+cont1+"/"+cont2+")= "+porcen1+"%";
        //System.out.println("The String is: " + s);
        //System.out.print("The ArrayList is: " + list);
        
        ////////////////////MATRIZ DEL UNIPROGRAMACION///////////////
        String [][]matriz = new String[listaObjetos.size()][cont3+1];
        int colu = 0;
        for( int j=0;j<listaObjetos.size();j++) {
            String s = listaObjetos.get(j).getCadena_ejecucion();
                                    System.out.println("El objeto numero  "+j+" contiene "+s);
            String[] strArr = s.split(""); //Splitting string into individual characters
            ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));
            int tamanio = lista.size();
            for( int x=0 ;x < tamanio;x++) {
                                        //System.out.println("SE ESTA COMPARANDO "+lista.get(x));
                if(lista.get(x).equals("R") == true ){
                    matriz[j][colu] = "R";
                    colu = colu+1;
                }else
                if(lista.get(x).equals("I") == true ){
                    matriz[j][colu] = "I";
                    colu = colu+1;
                }else{
                    matriz[j][colu] = "-";
                }           
            }
        }
        
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                //System.out.print(matrix[i][j] + " ");
                if(matriz[i][j] != "R" && matriz[i][j] != "I"){
                    matriz[i][j] ="-";
                }
            }
        }          
        
        System.out.println("MATRIZ UNIPROGRAMACION");
        System.out.println("valores introducidos en LA MATRIZ MULTIPROGRAMACION:");//MUESTRA LA MATRIZ MULTIPROGRAMACION
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }        
///////////////////////////////////////////////////////////////////////////////////////////////        
        /*
            PARTE MULTIPROGRAMACION
        */
                //System.out.println("PARTE MULTIPROGRAMACION");
        ///////////////////MATRIZ MULTIPROGRAMACION/////////////
        
        String [][]matrix = new String[listaOb.size()][cont3+1];
        int fila = 0;
        int columna = -1;
        int contadorBorrador= 0;
        int contadorVacio = listaOb.size() *2;
                
        String contiene = "";
        //while(listaObjetos.isEmpty() != true){
        while(contadorBorrador <= contadorVacio){
            for( int j=0;j<listaObjetos.size();j++) {
                if(listaObjetos.get(j).getCadena_ejecucion().contains("R") == true || listaObjetos.get(j).getCadena_ejecucion().contains("I") == true){
                                    //System.out.println("SI contiene R o I "+listaObjetos.get(j).getCadena_ejecucion());
                    String nuevaCadena= "";
                    String s = listaObjetos.get(j).getCadena_ejecucion();
                                    //System.out.println("El objeto numero  "+j+" contiene "+s);
                    String[] strArr = s.split(""); //Splitting string into individual characters
                    ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));

                    //int tamanio = lista.size();
                    int aux = 0;

                    if(lista.get(aux).equals("R") == true){
                        columna = columna+1;
                        matrix[j][columna] = "R";
                    }
                    if(lista.get(aux).equals("I") == true && j== (listaObjetos.size() -1) ){
                        
                        matrix[j][columna] = "I";
                        
                    }
                    if(lista.get(aux).equals("I") == true && j<(listaObjetos.size() -1)) {
                        matrix[j][columna] = "I";
                    }

                    int tamanio = lista.size();
                    for( int x=1 ;x < tamanio;x++) {
                        if(lista.get(x).equals("R") == true ){
                            nuevaCadena=nuevaCadena+"R";
                        }
                        if(lista.get(x).equals("I") == true ){
                            nuevaCadena=nuevaCadena+"I";
                        }           
                    }           
                                        //System.out.println("LA NUEVA CADENA DE "+j+ " ES "+nuevaCadena);
                    listaObjetos.get(j).setCadena_ejecucion(nuevaCadena);                   
                }else{//IF QUE REVISA R - I
                
                                        //System.out.println("BORRADOR "+ contadorBorrador+" VACIO "+ contadorVacio);
                    contadorBorrador = contadorBorrador + 1 ;
                }
            } //FIN DEL FOR QUE DIVIDE PROCESO
        }//FIN DEL WHILE

        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                //System.out.print(matrix[i][j] + " ");
                if(matrix[i][j] != "R" && matrix[i][j] != "I"){
                    matrix[i][j] ="-";
                }
            }
        }   
        
        System.out.println("MATRIZ MULTIPROGRAMACION");
        System.out.println("valores introducidos:");//MUESTRA LA MATRIZ MULTIPROGRAMACION
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }          
        
////////////////////////////MATRIZ CON UNI-MULTI PROGRAMACION//////////////
        int auxFil = 0;
        int auxCol = 0;
        int inicio = 0;
        auxCol = maxColu;
        auxFil = listaObjetos.size() + 1+ listaObjetos.size();
        String [][]matriT = new String[auxFil][auxCol];
                        //System.out.println("MATRIZ GRANDE FILAS "+auxFil+" COLUMNAS "+auxCol);
                        //System.out.println("LISTA DE OBJETOS "+listaObjetos.size());
        
                        //System.out.println("listaObjetos "+listaObjetos.size() +" auxCol "+auxCol);
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < maxColu; j++) {                            
                    matriT[i][j] = matriz[i][j]; 
                    //System.out.print(matriT[i][j]);
            }
            //System.out.println();
        }     
        inicio= listaObjetos.size()+1;
        int otroCon= 0;
                            //System.out.println("-----------------------------------------------------");
                            //System.out.println("inicio "+inicio +" fin "+ auxFil+" auxCol "+auxCol);
        for (int i = inicio; i < auxFil; i++) { 
            for (int j = 0; j < auxCol; j++) {
                    matriT[i][j] = matrix[otroCon][j];    
                    //System.out.print(matriT[i][j]);
            }
            otroCon= otroCon +1;
            System.out.println();
        }   
        
        System.out.println("AQUI EMPIEZAN LAS DOS MATRICES JUNTAS");
        colFin = maxColu;
        System.out.println("FILAS "+auxFil +" COLUMNAS "+maxColu);
        for (int i = 0; i < auxFil ; i++) { 
            for (int j = 0; j < maxColu; j++) {      
                if(matriT[i][j] != "R" && matriT[i][j] != "I"){
                    matriT[i][j] ="-";
                }
                    //matriT[i][j] = matriz[i][j]; 
                    System.out.print(matriT[i][j]);
            }
            System.out.println();
        }          
        
        
        maxColu = cont3+1;
        //System.out.println("NO SE QUE TIENE ESTE MAXCOLU "+maxColu);
        System.out.println("FIN DEL METODO PROCESAR URL");
        System.out.println("    ");
        
        return "El uso de la cpu se describe a continuacion: "+"\n"
                + resultadoProceso+"\n"
                ;
        //return matriT;
    }    
     
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////    
    
    /**
     * METODO DEL BOTON IMPRIMIR PARA PASAR LA MATRIZ
     * @return 
     */
    public String[][] pasarMatriz(){      
                        System.out.println("INICIO DEL METODO PASAR MATRIZ");
                        System.out.println("    ");
                        System.out.println(listaEnviar.toString());

            listaObjetos= listaEnviar;
            //System.out.println(listaObjetos.toString());
            listaOb = listaEnviar;
            //System.out.println(listaOb.toString());
        /**
         * FOR QUE REVISA EL CONTENIDO DE LOS PROCESOS DE FORMA UNIPROGRAMACION
         */   
        System.out.println("PARTE UNIPROGRAMACION");
        int arrayR[];
        arrayR = new int[listaObjetos.size()];
        int arrayI[];
        arrayI = new int[listaObjetos.size()];
        float cont1 = 0;
        float cont2 = 0;
        int cont3 = 0;
        float porcen1 = 0;
                
            
        for( int j=0;j<listaObjetos.size();j++) {
                        //System.out.println("for de objetos "+listaObjetos.get(j).getCadena_ejecucion());
            int cantR = 0;
            int cantI = 0;  
                            //System.out.println(cadenas.get(j));
            String s = listaObjetos.get(j).getCadena_ejecucion();
                            //System.out.println("este es "+s);
            String[] strArr = s.split(""); //Splitting string into individual characters
            ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));
            int tamanio = lista.size();
            for( int x=0 ;x < tamanio;x++) {
                if(lista.get(x).equals("R") == true ){
                    cantR=cantR+1;
                }else{
                    cantI=cantI+1;
                }           
            }
            arrayR[j]=cantR;
            arrayI[j]=cantI;
        }
        
        resultadoProceso= resultadoProceso + "%CPU Uniprogramming: (";
        for(int i=0;i<arrayR.length;i++){
            if(i < (arrayR.length-1)){
                resultadoProceso= resultadoProceso + arrayR[i]+"+";
            }else{
                resultadoProceso= resultadoProceso + arrayR[i]+") / "; 
            }            
            cont1 = cont1 + arrayR[i];
        }
        cont2 = cont2 + cont1;
        resultadoProceso= resultadoProceso + "((";
        for(int i=0;i<arrayR.length;i++){
            resultadoProceso= resultadoProceso + arrayR[i]+"+";   
        }        
        for(int i=0;i<arrayI.length;i++){
            if(i < (arrayI.length-1)){
                resultadoProceso= resultadoProceso + arrayI[i]+"+";
            }else{
                resultadoProceso= resultadoProceso + arrayI[i]+") = "; 
            }   
            cont2 = cont2 + arrayI[i];
        }        
        cont3 = (int) cont2;
        maxColu = cont3;
        porcen1 = (cont1/cont2)*100;
        resultadoProceso= resultadoProceso + "("+cont1+"/"+cont2+")= "+porcen1+"%";
        //System.out.println("The String is: " + s);
        //System.out.print("The ArrayList is: " + list);
        
        ////////////////////MATRIZ DEL UNIPROGRAMACION///////////////
        String [][]matriz = new String[listaObjetos.size()][cont3+1];
        int colu = 0;
        for( int j=0;j<listaObjetos.size();j++) {
            String s = listaObjetos.get(j).getCadena_ejecucion();
                                    System.out.println("El objeto numero  "+j+" contiene "+s);
            String[] strArr = s.split(""); //Splitting string into individual characters
            ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));
            int tamanio = lista.size();
            for( int x=0 ;x < tamanio;x++) {
                                        //System.out.println("SE ESTA COMPARANDO "+lista.get(x));
                if(lista.get(x).equals("R") == true ){
                    matriz[j][colu] = "R";
                    colu = colu+1;
                }else
                if(lista.get(x).equals("I") == true ){
                    matriz[j][colu] = "I";
                    colu = colu+1;
                }else{
                    matriz[j][colu] = "-";
                }           
            }
        }
        
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                //System.out.print(matrix[i][j] + " ");
                if(matriz[i][j] != "R" && matriz[i][j] != "I"){
                    matriz[i][j] ="-";
                }
            }
        }          
        
        System.out.println("MATRIZ UNIPROGRAMACION");
        System.out.println("valores introducidos en LA MATRIZ MULTIPROGRAMACION:");//MUESTRA LA MATRIZ MULTIPROGRAMACION
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }        
///////////////////////////////////////////////////////////////////////////////////////////////        
        /*
            PARTE MULTIPROGRAMACION
        */
                //System.out.println("PARTE MULTIPROGRAMACION");
        ///////////////////MATRIZ MULTIPROGRAMACION/////////////
        
        String [][]matrix = new String[listaOb.size()][cont3+1];
        int fila = 0;
        int columna = -1;
        int contadorBorrador= 0;
        int contadorVacio = listaOb.size() *2;
                
        String contiene = "";
        //while(listaObjetos.isEmpty() != true){
        while(contadorBorrador <= contadorVacio){
            for( int j=0;j<listaObjetos.size();j++) {
                if(listaObjetos.get(j).getCadena_ejecucion().contains("R") == true || listaObjetos.get(j).getCadena_ejecucion().contains("I") == true){
                                    //System.out.println("SI contiene R o I "+listaObjetos.get(j).getCadena_ejecucion());
                    String nuevaCadena= "";
                    String s = listaObjetos.get(j).getCadena_ejecucion();
                                    //System.out.println("El objeto numero  "+j+" contiene "+s);
                    String[] strArr = s.split(""); //Splitting string into individual characters
                    ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));

                    //int tamanio = lista.size();
                    int aux = 0;

                    if(lista.get(aux).equals("R") == true){
                        columna = columna+1;
                        matrix[j][columna] = "R";
                    }
                    if(lista.get(aux).equals("I") == true && j== (listaObjetos.size() -1) ){
                        
                        matrix[j][columna] = "I";
                        
                    }
                    if(lista.get(aux).equals("I") == true && j<(listaObjetos.size() -1)) {
                        matrix[j][columna] = "I";
                    }

                    int tamanio = lista.size();
                    for( int x=1 ;x < tamanio;x++) {
                        if(lista.get(x).equals("R") == true ){
                            nuevaCadena=nuevaCadena+"R";
                        }
                        if(lista.get(x).equals("I") == true ){
                            nuevaCadena=nuevaCadena+"I";
                        }           
                    }           
                                        //System.out.println("LA NUEVA CADENA DE "+j+ " ES "+nuevaCadena);
                    listaObjetos.get(j).setCadena_ejecucion(nuevaCadena);                   
                }else{//IF QUE REVISA R - I
                
                                        //System.out.println("BORRADOR "+ contadorBorrador+" VACIO "+ contadorVacio);
                    contadorBorrador = contadorBorrador + 1 ;
                }
            } //FIN DEL FOR QUE DIVIDE PROCESO
        }//FIN DEL WHILE

        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                //System.out.print(matrix[i][j] + " ");
                if(matrix[i][j] != "R" && matrix[i][j] != "I"){
                    matrix[i][j] ="-";
                }
            }
        }   
        
        System.out.println("MATRIZ MULTIPROGRAMACION");
        System.out.println("valores introducidos:");//MUESTRA LA MATRIZ MULTIPROGRAMACION
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }          
        
////////////////////////////MATRIZ CON UNI-MULTI PROGRAMACION//////////////
        int auxFil = 0;
        int auxCol = 0;
        int inicio = 0;
        auxCol = maxColu;
        auxFil = listaObjetos.size() + 1+ listaObjetos.size();
        String [][]matriT = new String[auxFil][auxCol];
                        //System.out.println("MATRIZ GRANDE FILAS "+auxFil+" COLUMNAS "+auxCol);
                        //System.out.println("LISTA DE OBJETOS "+listaObjetos.size());
        
                        //System.out.println("listaObjetos "+listaObjetos.size() +" auxCol "+auxCol);
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < maxColu; j++) {                            
                    matriT[i][j] = matriz[i][j]; 
                    //System.out.print(matriT[i][j]);
            }
            //System.out.println();
        }     
        inicio= listaObjetos.size()+1;
        int otroCon= 0;
                            //System.out.println("-----------------------------------------------------");
                            //System.out.println("inicio "+inicio +" fin "+ auxFil+" auxCol "+auxCol);
        for (int i = inicio; i < auxFil; i++) { 
            for (int j = 0; j < auxCol; j++) {
                    matriT[i][j] = matrix[otroCon][j];    
                    //System.out.print(matriT[i][j]);
            }
            otroCon= otroCon +1;
            System.out.println();
        }   
        
        System.out.println("AQUI EMPIEZAN LAS DOS MATRICES JUNTAS");
        colFin = maxColu;
        System.out.println("FILAS "+auxFil +" COLUMNAS "+maxColu);
        for (int i = 0; i < auxFil ; i++) { 
            for (int j = 0; j < maxColu; j++) {      
                if(matriT[i][j] != "R" && matriT[i][j] != "I"){
                    matriT[i][j] ="-";
                }
                    //matriT[i][j] = matriz[i][j]; 
                    System.out.print(matriT[i][j]);
            }
            System.out.println();
        }                        
                        
        System.out.println("FIN DEL METODO PASAR MATRIZ");
        System.out.println("    ");
        return matriT;
//                return "El uso de la cpu se describe a continuacion: "+"\n"
//                + resultadoProceso+"\n"
//                ;
    }    
    
    //String [][]matrix1 = new String[listaObjetos.size()][maxColu];
    //matrix1= matrix.
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////    
    /**
     * METODO DEL BOTON IMPRIMIR PARA PASAR LOS VALORES DE LA MATRIZ
     * @return 
     */
    public int[] pasarValores(){      
        
            int[] valores = new int[2];
        
        valores[0] = filFin;   // Integer
        valores[1] = colFin; // Double
        
        return valores;
    }    
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////            
    public void imprimirPDF(String[][] matrix, int fila , int colu) throws FileNotFoundException, DocumentException {
        System.out.println("AQUI EMPIEZA EL METODO IMPRIMIR");
            int fil = 0 ;
            int col = 0 ;  
            String contenido = "";
            fil = fila;
            col = colu;
            String [][]matrii= new String[fil][col];
            matrii = matrix;
        Document documento = new Document();
        //FileOutputStream ficheroPdf = new FileOutputStream("respuestas.pdf");
        FileOutputStream ficheroPdf = new FileOutputStream("C:\\Users\\Jorge Orlando Vera\\OneDrive\\Documentos\\PROYECTOS\\NetBeans\\SISTEMAS OPERATIVOS\\simulador-uni-multi-actividad-2\\src\\pdf//respuestas.pdf");
        
        
//PdfWriter.getInstance(documento, new FileOutputStream("C:\\Users\\Jorge Orlando Vera\\OneDrive\\Documentos\\PROYECTOS\\NetBeans\\Analisis de Algoritmos\\actividad-5-codigos-fizz-buzz\\src\\pdf"));        
//PdfWriter.getInstance(documento, new FileOutputStream("C:\\Users\\Jorge Orlando Vera\\OneDrive\\Documentos\\PROYECTOS\\NetBeans\\Analisis de Algoritmos\\actividad-5-codigos-fizz-buzz\\src\\pdf"));
            
            PdfWriter.getInstance(documento,ficheroPdf);
        documento.open();
        Paragraph titulo = new Paragraph(" Actividad 2 - Simulador de Uni-Multiprogramación \n\n",
                FontFactory.getFont("arial",
                        22,
                        Font.BOLD,
                        BaseColor.RED
                        )
        );
         documento.add(titulo);
         titulo.setAlignment(Element.ALIGN_JUSTIFIED);
         //int vari=0;
          //int auxB=0;          
        // Creamos una tabla
        
        PdfPTable tabla = new PdfPTable(col);
        
        for (int i = 0; i < fil ; i++) { 
            for (int j = 0; j < col; j++) {      
                    //matriT[i][j] = matriz[i][j]; 
                    //System.out.println(" EN LA CELDA HAY "+matrii[i][j]);
                    //contenido = matrii[i][j];
                    //tabla.addCell(contenido);
                    System.out.print(matrii[i][j]);
            }
            System.out.println();
        }   
         
//                System.out.println("MATRIZ UNIPROGRAMACION");
//                System.out.println("valores introducidos:");//MUESTRA LA MATRIZ MULTIPROGRAMACION
//        for (int i = 0; i < listaObjetos.size(); i++) { 
//            for (int j = 0; j < (maxColu); j++) {
//                System.out.print(matriz[i][j] + " ");
//            }
//            System.out.println();
//        }      
//                System.out.println("MATRIZ MULTIPROGRAMACION");
//                System.out.println("valores introducidos:");//MUESTRA LA MATRIZ MULTIPROGRAMACION
//        for (int i = 0; i < listaObjetos.size(); i++) { 
//            for (int j = 0; j < (maxColu); j++) {
//                System.out.print(matrix[i][j] + " ");
//            }
//            System.out.println();
//        } 
//        
//        for (int i = 0; i < matriz.length; i++) { 
//            for (int j = 0; j < matriz[i].length; j++) {
//                tabla.addCell(matriz[i][j]+"");
//                vari=j+1;
//                while(vari< maxColu && vari>=matriz[i].length){
//                    tabla.addCell(" ");
//                    vari++;
//                }
//            }
//        }     
        

        // Añadimos la tabla al documento
        documento.add(tabla);        
        // Se cierra el documento
        documento.close();
    }
    
//    public String cargarURL(String enlace){      
//        String listaProcesos = "";
//        //String procesos;
//        //String url="https://madarme.co/persistencia/process.txt";
//        String url= enlace;
//        String comp= "R";
//        ArchivoLeerURL file=new ArchivoLeerURL(url);
//        Object v[]=file.leerArchivo();
//        short i=0;
//        for(Object datos:v){
//            //System.out.println("Línea "+(i++)+":"+datos.toString());
//            cadenas.add(datos.toString());             
//        }
//        
//        for( int j=0;j<cadenas.size();j++) {
//            //System.out.println(cadenas.get(j));
//            String s = cadenas.get(j);
//            String[] strArr = s.split(""); //Splitting string into individual characters
//            ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));
//            int tamanio = lista.size();
//            for( int x=0 ;x < tamanio;x++) {
//                if(x == 0 ){
//                    if(lista.get(x).equals(comp) == false ){
//                        System.out.println(lista.get(x) + "R "+ x);
//                        return "ERROR el proceso "+j+" no cumple con los requicitos";
//                    }
//                }
//                if(x == (tamanio-1) ){
//                    if(lista.get(x).equals(comp) == false ){
//                        System.out.println(lista.get(x) + "R");
//                        return "ERROR el proceso "+j+" no cumple con los requicitos";
//                    }
//                }                
//            }
//            //String listaProcesos ;
//            listaProcesos=listaProcesos+"P"+j+"=>"+" "+cadenas.get(j)+"\n";
//            System.out.println(listaProcesos);
//            //ArrayList<String> list = new ArrayList<String>(Arrays.asList(strArr));
//        }
//            
//
//        //System.out.println("The String is: " + s);
//        //System.out.print("The ArrayList is: " + list);
//        
//        return "Los procesos han sido cargados con exito, con la siguiente informacion: "+"\n"
//                + listaProcesos+"\n"
//                ;
//    }
           
}
