package Listas;

import javax.swing.*;

public class TestLista {

    public static void main(String[] args) {

        int opcion=0;
        int elemento;
        Lista lista = new Lista();

        do{
            try{

                opcion=Integer.parseInt(JOptionPane.showInputDialog(null,
                        "1. Insertar un elemento al inicio\n"+
                                "2. Insertar un elemento al final\n"+
                                "3. Insertar un elemento en medio\n"+
                                "4. Eliminar un elemento al inicio\n"+
                                "5. Eliminar un elemento al final\n"+
                                "6. Eliminar un elemento en medio\n"+
                                "7. Buscar un elemento\n"+
                                "8. Mostrar los datos de la lista\n"+
                                "9. Salir\n","Menu de opciones",3));


                switch (opcion){
                    case 0: break;
                    case 1: //Insertar un elemento al inicio
                        try {
                            elemento = Integer.parseInt(JOptionPane.showInputDialog(null,
                                    "Ingresa el elemento: ",
                                    "Insertar al inicio: ", 3));
                            lista.insertarInicio(elemento);
                        }catch (NumberFormatException n){
                            JOptionPane.showInputDialog(null,"Error"+n.getMessage(),"Error de ingreso",0);
                        }
                        break;
                    case 2: //Insertar un elemento al Final
                        try {
                            elemento = Integer.parseInt(JOptionPane.showInputDialog(null,
                                    "Ingresa el elemento: ",
                                    "Insertar al Final: ", 3));
                            lista.insertarFinal(elemento);
                        }catch (NumberFormatException n){
                            JOptionPane.showInputDialog(null,"Error"+n.getMessage(),"Error de ingreso",0);
                        }
                        break;
                    case 3: break;
                    case 4: //Eliminar elemento al inicio
                        elemento=lista.eliminarInicio();
                        JOptionPane.showInputDialog(null,"Se eliminó al elemento","Eliminar elemento al inicio ",1);
                        break;
                    case 5: break;
                    case 6: break;
                    case 7: //Buscar elemento en lista
                        try {
                            elemento = Integer.parseInt(JOptionPane.showInputDialog(null,
                                    "Ingresa el elemento a buscar: ",
                                    "Buscar elemento: ", 3));
                            if(lista.buscarEnLista(elemento)){
                                JOptionPane.showInputDialog(null,elemento+" encontrado en la lista","Elemento encontrado",1);
                            }else{
                                JOptionPane.showInputDialog(null,elemento+" No encontrado en la lista","Elemento No encontrado",0);
                            }
                        }catch (NumberFormatException n){
                            JOptionPane.showInputDialog(null,"Error"+n.getMessage(),"Error de ingreso",0);
                        }
                        break;
                    case 8:
                        lista.mostrarLista();
                        break;
                    case 9:
                        JOptionPane.showInputDialog(null,"Programa Finalizado");
                        break;
                    default:
                        JOptionPane.showInputDialog(null,"Opcion Incorecta");
                        break;
                }

            }catch (Exception e){
                JOptionPane.showInputDialog(null,"Error"+e.getMessage(),"Error de opción",JOptionPane.ERROR_MESSAGE);
            }
        }while(opcion!=9);

    }
}
