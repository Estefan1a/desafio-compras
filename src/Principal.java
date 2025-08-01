import java.util.*;

public class Principal {

    public static void main(String[] args) {
        int opcion = 1;
        String nombre;
        double precio;

        Scanner teclado = new Scanner(System.in);
        System.out.println("Escriba el límite de la tarjeta: ");
        double limite = teclado.nextDouble();

        TarjetaDeCredito tarjeta = new TarjetaDeCredito(limite);


        while (opcion != 0){

            System.out.println("Incerta el producto");
            nombre = teclado.next();
            System.out.println("Incerte el precio del producto");
            precio = Double.valueOf(teclado.next());


            Compra compra = new Compra(precio, nombre);
            boolean compraRealizada = tarjeta.lanzarCompra(compra);

            if (compraRealizada) {
                System.out.println("Compra realizada!");
                System.out.println("Desea agregar un otro producto? (1 = Si, 0 = Salir)");
                opcion = teclado.nextInt();
            } else {
                System.out.println("Saldo insuficiente!");
                opcion = 0;
            }

        }
        
        Collections.sort(tarjeta.getListaDeCompras());

        System.out.println("***********************");
        System.out.println("COMPRAS REALIZADAS:\n");
        for (Compra compra : tarjeta.getListaDeCompras()) {
            System.out.println(compra.getDescripcion() + " - " +compra.getValor());
        }
        System.out.println("\n***********************");
        System.out.println("\nSaldo de la tarjeta: " +tarjeta.getSaldo());

    }

}
