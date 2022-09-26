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
    
    int filFin1 = 0;
    int colFin1 = 0;
    int tamanio = 0;
    ArrayList<Proceso> listaEnviar=new ArrayList();//LA LISTA DE PROCESAR
    String resultadoProceso = "";
    
    String [][]matrix2 = new String[100][50];
    
    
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
            //int tamanio = lista.size();
            tamanio = lista.size();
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
            
            filFin1= tamanio +1+ tamanio;
            
        return "Los procesos han sido cargados con exito, con la siguiente informacion: "+"\n"
                + listaProcesos+"\n"
                ;
    }    
    
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////    
    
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
////////////////////////////////////////////////////////////////////////////////////////////////////////////
/////////////////////////////////////////////////MATRIZ DEL UNIPROGRAMACION/////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////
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
        //colFin1 =       (int) (cont1 + cont2);
        
        System.out.println("MATRIZ UNIPROGRAMACION");
        System.out.println("valores introducidos en LA MATRIZ MULTIPROGRAMACION:");//MUESTRA LA MATRIZ MULTIPROGRAMACION
        for (int i = 0; i < listaObjetos.size(); i++) { 
            for (int j = 0; j < (cont3+1); j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }        
        /*
            PARTE MULTIPROGRAMACION
        */
                //System.out.println("PARTE MULTIPROGRAMACION");
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////MATRIZ MULTIPROGRAMACION//////////////////////////////
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////        
        String [][]matrix = new String[listaOb.size()][cont3+1];
        int fila = 0;
        int columna = -1;
        int contadorBorrador= 0;
        int coluR = -1;
        int contadorVacio = listaOb.size() *10;
        String contiene = "";
        int otroContador = 0;
        int diferenciador = -1;
        int auxDiferenciador = 0;
        
        //while(listaObjetos.isEmpty() != true){
        while(contadorBorrador <= contadorVacio){
            System.out.println(" ");
            System.out.println("CONTADORBORRADOR "+contadorBorrador+" contadorVacio "+contadorVacio);
            System.out.println(" ");
            System.out.println(listaObjetos.toString());
            for( int j=0;j<listaObjetos.size();j++) {                
                columna = coluR ; 
                
                if(diferenciador == j){
                   columna = auxDiferenciador ;
                }
                //columna = coluR ;
    //int aux = 0;
                if(listaObjetos.get(j).getCadena_ejecucion().contains("R") == true || listaObjetos.get(j).getCadena_ejecucion().contains("I") == true){
                                    //System.out.println("SI contiene R o I "+listaObjetos.get(j).getCadena_ejecucion());
                    String nuevaCadena= "";
                    String s = listaObjetos.get(j).getCadena_ejecucion();
                                    System.out.println("El objeto numero  "+j+" contiene "+s+"  TTTTTTTTTTTTTTTTTT");
                    String[] strArr = s.split(""); //Splitting string into individual characters
                    ArrayList<String> lista = new ArrayList<String>(Arrays.asList(strArr));
                    
                    //int tamanio = lista.size();
                    
                    int aux = 0;
                    boolean ayuda = true;
                    

                    
                    if(lista.get(aux).equals("R") == true ){
                        while(lista.get(aux).equals("R") == true  && (ayuda ==true) ){
                                    System.out.println("AUX ERA "+aux+ "EL LIMITE ES "+lista.size());
                                    System.out.println(lista.get(aux) + " COMPARADO CON R");
                            columna = columna+1;
                            matrix[j][columna] = "R";                                
                            aux =aux +1; 
                            
                            if(aux == lista.size()){
                                System.out.println("AQUI SE ROMPE "+aux +" EL TAMAÑO ES "+lista.size()+" hhhhhhhhhhhhhhhhhhhhhhhhhhhhh");
                                aux =aux -1; 
                                ayuda = false;
                            }                            
                            
                                System.out.println("AUX VALE "+aux+ "EL LIMITE ES "+lista.size());                            
                            coluR = coluR + 1;
                            diferenciador = j;////////////////////////////
                        }
                        System.out.println("SALIO DEL IF DE R");
                    }
                    if(lista.get(aux).equals("I") == true  ){                        
                        while(lista.get(aux).equals("I") == true && (ayuda ==true)){
                                    System.out.println("AUX ERA "+aux+ "EL LIMITE ES "+lista.size());
                                    System.out.println(lista.get(aux) + " COMPARADO CON I");
                            columna = columna+1;
                            matrix[j][columna] = "I";
                            aux =aux +1; 
                            
                            if(aux == lista.size()){
                                aux =aux -1; 
                                ayuda = false;
                            }                            
                            
                                System.out.println("AUX VALE "+aux+ "EL LIMITE ES "+lista.size()); 
                        }                                       
                        System.out.println("SALIO DEL IF DE I");
                    }
                    
                    if(ayuda == false){
                        aux =aux +1; 
                    }
                    int tamanio = lista.size();
                                //System.out.println("VARIABLE AUX ES "+aux+" VARIABLE TAMAÑO ES "+tamanio);  
                                
                    if(aux < tamanio){
                        for( int x=aux ;x < tamanio;x++) {
                            System.out.println("EN LA NUEVA CADENA AUX VALE "+x+ " EL LIMITE ES "+tamanio); 
                            if(lista.get(x).equals("R") == true ){
                                nuevaCadena=nuevaCadena+"R";
                                System.out.println("si se añade R "+nuevaCadena);
                            }
                            if(lista.get(x).equals("I") == true ){
                                nuevaCadena=nuevaCadena+"I";
                                System.out.println("si se añade I "+nuevaCadena);
                            }           
                        }                        
                    } 
                                

                    
                    
                                        System.out.println("LA NUEVA CADENA DE "+j+ " ES "+nuevaCadena);
                    listaObjetos.get(j).setCadena_ejecucion(nuevaCadena);  
                    auxDiferenciador= columna;
                }else{//IF QUE REVISA R - I                
                                        //System.out.println("BORRADOR "+ contadorBorrador+" VACIO "+ contadorVacio);
                    //listaObjetos.remove(j);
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
        
        int totalOcupado = 0;
        for (int j = 0; j < (cont3+1); j++) {
            for (int i = 0; i < listaObjetos.size(); i++) { 
                //System.out.print(matrix[i][j] + " ");                
                if(matrix[i][j] == "R" || matrix[i][j] == "R"){
                    totalOcupado = totalOcupado+1;
                }
            }
            //System.out.println();
        }
        
        resultadoProceso= resultadoProceso +"\n"+ "%CPU Multiprogramming: (";
        for(int i=0;i<arrayR.length;i++){
            if(i < (arrayR.length-1)){
                resultadoProceso= resultadoProceso + arrayR[i]+"+";
            }else{
                resultadoProceso= resultadoProceso + arrayR[i]+") / ("; 
            }            
            //cont1 = cont1 + arrayR[i];
        }        
        for(int i=0;i<arrayR.length;i++){
            if(i < (arrayR.length-1)){
                resultadoProceso= resultadoProceso + arrayR[i]+"+";
            }else{
                resultadoProceso= resultadoProceso + arrayR[i]+") = "; 
            }            
            //cont1 = cont1 + arrayR[i];
        }         
        float porcen2 = 0;
        int variable = 0;
        variable =      (int) (cont1 + 1);
        porcen2 = (cont1/variable)*100;
       resultadoProceso= resultadoProceso + "("+cont1+"/"+variable+")= "+porcen2+"%";
        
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
        System.out.println("FILAS "+auxFil +" COLUMNAS "+maxColu);  filFin1=auxFil;  colFin1 = maxColu;
        for (int i = 0; i < auxFil ; i++) { 
            for (int j = 0; j < maxColu; j++) {      
                if(matriT[i][j] != "R" && matriT[i][j] != "I"){
                    matriT[i][j] ="-";
                }
                    //matriT[i][j] = matriz[i][j]; 
                    matrix2[i][j] = matriT[i][j]; 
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
    }    
     
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////    
    
    /**
     * METODO DEL BOTON IMPRIMIR PARA PASAR LA MATRIZ
     * @return 
     */
    public String[][] pasarMatriz(){      
        
        return matrix2;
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
        
        valores[0] = filFin1;   // Integer
        valores[1] = colFin1; // Double
        
        return valores;
    }    
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////            
    public String imprimirPDF(String[][] matrix, int fila , int colu) throws FileNotFoundException, DocumentException {
                            //System.out.println("");
                            //System.out.println("AQUI EMPIEZA EL METODO IMPRIMIR");
            //String textoImprimir = "";
                            
            int fil = 0 ;
            int col = 0 ;              
            String contenido = "";
            fil = fila;
            col = colu;
                            //System.out.println("FILAS "+fil+" COLUMNAS "+col);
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
        String posicion = "";
        for(int i = 0; i < col ; i++){
            posicion = ""+(i+1);
                      PdfPCell cell = new PdfPCell(new Paragraph(posicion)); 
            //cell.setColspan(2); // colspan 
            //cell.setHorizontalAlignment(Element.ALIGN_CENTER); 
            cell.setBackgroundColor(BaseColor.WHITE); 
            tabla.addCell(cell);    
        }
        
        for (int i = 0; i < fil ; i++) { 
            for (int j = 0; j < col; j++) {      
                    //matriT[i][j] = matriz[i][j]; 
                    //System.out.println(" EN LA CELDA HAY "+matrii[i][j]);
                        
                    contenido = matrii[i][j];
                    if(contenido.equals("R")){
                        PdfPCell cell = new PdfPCell(new Paragraph(contenido)); 
            //cell.setColspan(2); // colspan 
            //cell.setHorizontalAlignment(Element.ALIGN_CENTER); 
            cell.setBackgroundColor(BaseColor.GREEN); 
            tabla.addCell(cell);   
                    }else
                    if(contenido.equals("I")){
                        PdfPCell cell = new PdfPCell(new Paragraph(contenido)); 
            //cell.setColspan(2); // colspan 
            //cell.setHorizontalAlignment(Element.ALIGN_CENTER); 
            cell.setBackgroundColor(BaseColor.YELLOW); 
            tabla.addCell(cell);   
                    }else
                    if(contenido.equals("-")){
                        PdfPCell cell = new PdfPCell(new Paragraph(contenido)); 
            //cell.setColspan(2); // colspan 
            //cell.setHorizontalAlignment(Element.ALIGN_CENTER); 
            cell.setBackgroundColor(BaseColor.WHITE); 
            tabla.addCell(cell);   
                    }
                  
                    
                    //tabla.addCell(contenido);
                    System.out.print(matrii[i][j]);
            }
            System.out.println();
        }   
                documento.add(tabla);        
        // Se cierra el documento
        documento.close();

        return "El archivo pdf con las respuestas fue creaado en:"+"\n"+"src\\pdf//respuestas.pdf";
    }
}


         