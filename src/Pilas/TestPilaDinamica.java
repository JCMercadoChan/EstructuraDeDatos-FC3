package Pilas;

import javax.swing.*;

public class TestPilaDinamica {
    public static void main(String[] args) {
        int opcion = 0, elemento = 0;
        PilaDinamica pila = new PilaDinamica();
        do{
            try{
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "1. Empujar un elemento en la Pila\n"
                                +"2. Sacar un elemento en la Pila\n"
                                + "3. ¿La pila esta vacia?\n"
                                + "4. ¿Que elemento esta en la cima?\n"
                                + "5. Tamaño de la pila\n"
                                + "6. Vaciar pila\n"
                                + "7. Salir\n" +
                                "que desesas hacer?", "Menu",
                        JOptionPane.INFORMATION_MESSAGE));
                switch (opcion){
                    case 1:
                        elemento = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Ingrese el elemento a empujar en la fila", "Apilando datos",
                                JOptionPane.INFORMATION_MESSAGE));
                        pila.empujar(elemento);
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
                        if(!pila.estaVacia()){
                            JOptionPane.showMessageDialog(null, "El elemento que se encuentra en la cima es "+ pila.cima(),
                                    "Cima de la pila",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La pila esta Vacia",
                                    "Pila vacia",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 5:
                        JOptionPane.showMessageDialog(null, "El tamaño de la pila es "+ pila.tamañoPila(),
                                "Tamaño de la Pila",JOptionPane.INFORMATION_MESSAGE);
                        break;

                    case 6:
                        if(!pila.estaVacia()){
                            pila.limpiarPila();
                            JOptionPane.showMessageDialog(null, "La pila se ha vaciado",
                                    "Vaciando pila",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La pila esta vacia, no hay nada que vaciar ",
                                    "Pila vacia",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 7:
                        JOptionPane.showMessageDialog(null, "Aplicacion finalizada",
                                "Fin",JOptionPane.INFORMATION_MESSAGE);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion incorrecta",
                                "Error",JOptionPane.ERROR_MESSAGE);

                }
            }catch(NumberFormatException n){
                JOptionPane.showMessageDialog(null, "Error" + n.getMessage());
            }
        }while(opcion!= 7);
    }
}
