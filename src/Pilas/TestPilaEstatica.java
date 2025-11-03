package Pilas;

import javax.swing.*;

public class TestPilaEstatica {
    public static void main(String[] args) {

        int opcion=0,elemento,tamanio;
        boolean estado=false;

        try{
            tamanio = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "¿De que tamaño quieres la Pila?", "Solicitando el Tamaño",
                    JOptionPane.INFORMATION_MESSAGE));

            PilaEstatica pila =new PilaEstatica(tamanio);
            do{
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "1. Empujar un elemento en la Pila\n"
                                +"2. Sacar un elemento de la Pila\n"
                                +"3. ¿La Pila esta Vacia?\n"
                                +"4. ¿La Pila esta Llena?\n"
                                +"5. ¿Que elemento esta en la Cima?\n"
                                +"6. Tamaño de la Pila\n"
                                +"7. Salir\n"
                                + "Que deseas hacer?", "Manu de Opciones",
                        JOptionPane.INFORMATION_MESSAGE));
                switch (opcion){
                    case 1:
                        elemento = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Ingrese el elemento a empujar en la fila", "Apilando datos",
                                JOptionPane.INFORMATION_MESSAGE));
                        if (!pila.estaLlena()){
                            pila.empujar(elemento);
                        } else {
                            JOptionPane.showMessageDialog(null, "La pila esta llena",
                                    "Pila llena",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 2:
                        if(!pila.estaVacia()){
                            JOptionPane.showMessageDialog(null, "El elemento obtenido es "+
                                            pila.sacar(),
                                    "Obteniendo datos de la Pila",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La pila esta Vacia",
                                    "Pila vacia",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 3:
                        if(pila.estaVacia()){
                            JOptionPane.showMessageDialog(null, "La pila esta Vacia",
                                    "Pila vacia",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La pila NO esta Vacia",
                                    "La Pila contiene datos",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 4:
                        if(pila.estaLlena()){
                            JOptionPane.showMessageDialog(null, "La pila esta Llena",
                                    "Pila Llena",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La pila NO esta Llena",
                                    "La Pila contiene espacio aun",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 5:
                        if(!pila.estaVacia()){
                            JOptionPane.showMessageDialog(null, "El elemento que se encuentra en la cima es "+ pila.cimaPila(),
                                    "Cima de la pila",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La pila esta Vacia",
                                    "Pila vacia",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 6:
                        JOptionPane.showMessageDialog(null, "El tamaño de la Pila es " + pila.tamanioPila(),
                                "Tamaño de la Pila",JOptionPane.INFORMATION_MESSAGE);
                        break;

                    case 7:
                        JOptionPane.showMessageDialog(null, "Aplicacion finalizada",
                                "Fin",JOptionPane.INFORMATION_MESSAGE);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion incorrecta",
                                "Error",JOptionPane.ERROR_MESSAGE);

                }
            }while(opcion!=7);

        }catch (NumberFormatException n){
            JOptionPane.showMessageDialog(null,"Error "+ n.getMessage());
        }
    }
}
