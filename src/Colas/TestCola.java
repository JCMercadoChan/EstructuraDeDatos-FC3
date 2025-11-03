package Colas;

import javax.swing.*;

public class TestCola {
    public static void main(String[] args) {
        int opcion = 0, elemento = 0;
        Cola colita = new Cola();
        do{
            try{
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "1. Insertar un elemento en la cola\n"
                                + "2. Quitar un elemento de la Cola\n"
                                + "3. ¿La Cola esta vacia?\n"
                                + "4. Elemento ubicado al Inicio de la Cola\n"
                                + "5. Tamaño de la Cola\n"
                                + "6. Salir\n" ,
                        JOptionPane.QUESTION_MESSAGE));
                switch (opcion){
                    case 1:
                        elemento = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Ingrese el elemento a Insertar", "Insertando en la Cola",
                                JOptionPane.QUESTION_MESSAGE));
                        colita.insertar(elemento);
                        break;

                    case 2:
                        if(!colita.estaVacia()){
                            JOptionPane.showMessageDialog(null, "El elemento Atendido es "+
                                            colita.quitar(),
                                    "Quitando elementos de la Cola",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La Cola esta Vacia",
                                    "Cola vacia",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 3:
                        if(colita.estaVacia()){
                            JOptionPane.showMessageDialog(null, "La Cola esta Vacia",
                                    "Cola vacia",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La Cola NO esta Vacia",
                                    "Cola No vacia",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 4:
                        if(!colita.estaVacia()){
                            JOptionPane.showMessageDialog(null, "El elemento ubicado al inicio de la Cola es "+ colita.inicioCola(),
                                    "Cola Inicio",JOptionPane.INFORMATION_MESSAGE);
                        }else{
                            JOptionPane.showMessageDialog(null, "La Cola esta Vacia",
                                    "Cola vacia",JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;

                    case 5:
                        JOptionPane.showMessageDialog(null, "El tamaño de la Cola es "+ colita.tamanioCola(),
                                "Tamaño de la Cola",JOptionPane.INFORMATION_MESSAGE);
                        break;

                    case 6:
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
        }while(opcion!= 6);
    }
}
