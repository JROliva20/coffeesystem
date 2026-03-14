import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // 1 pedir nombre client
        // 2 mostrar menu
        // 3 elegir producto
        // 4 pedir cantidad
        // 5 calcular total
        // 6 mostrar ticket

        System.out.println("Sistema Corral Coffee");
        System.out.print("Ingrese el nombre del cliente: ");
        String nombredelcliente = sc.nextLine();
        System.out.println("======Bienvenido a The Corral Coffee====== " + nombredelcliente);
        double total = 0;
        int continuar = 1;
        int pago;
        String metodopago = "";
        while (continuar == 1) {
            System.out.println("Nuestro Menu");
            System.out.println("1. Capuchino G - Q27");
            System.out.println("2. Café Americano G - Q19");
            System.out.println("3. Desayuno Americano - Q68");
            System.out.println("4. Desayuno de Gaby - Q79 ");
            System.out.println("5. Burrito Corral - Q85 ");
            System.out.println("6. Limonada Exotica - Q35 ");
            System.out.println("7. Smoothie Maracuya - Q25");
            System.out.println("8. Crepa Oreo - Q49");
            System.out.println("9. Waffle The Corral - Q45 ");
            System.out.println("10. Quesillo de la Casa - Q30");
            System.out.println("Que ordenaras hoy: ");
            double precio = 0;
            int opcion = sc.nextInt();
            if (opcion == 1) {
                System.out.println(" Elegistes: Capuchino G ");
                precio = 27;
            } else if (opcion == 2) {
                System.out.println("Elegistes: Café Americano G ");
                precio = 19;
            } else if (opcion == 3) {
                System.out.println(" Elegistes: Desayuno Americano ");
                precio = 68;
            } else if (opcion == 4) {
                System.out.println(" Elegistes: Desayuno de Gaby ");
                precio = 79;
            } else if (opcion == 5) {
                System.out.println(" Elegistes: Burrito Corral ");
                precio = 85;
            } else if (opcion == 6) {
                System.out.println(" Elegistes: Limonada Exotica ");
                precio = 35;
            } else if (opcion == 7) {
                System.out.println(" Elegistes: Smoothie Maracuya ");
                precio = 25;
            } else if (opcion == 8) {
                System.out.println(" Elegistes: Crepa Oreo ");
                precio = 49;
            } else if (opcion == 9) {
                System.out.println(" Elegistes: Waffle The Corral ");
                precio = 45;
            } else if (opcion == 10) {
                System.out.println(" Elegistes: Quesillo de la Casa ");
                precio = 30;
            } else {
                System.out.println("Opción no valida");
            }
            System.out.println("Cantidad: ");
            int cantidad = sc.nextInt();
            double subtotal = precio * cantidad;
            total = total + subtotal;
            System.out.println("Subtotal: Q" + subtotal);
            System.out.println("Desea agregar otro producto?");
            System.out.println("1. Si");
            System.out.println("2. No");
            continuar = sc.nextInt();
            }

           System.out.println("Metodo de pago");
            System.out.println("1. Efectivo");
            System.out.println("2. Tarjeta Credi/Debi");
            pago = sc.nextInt();
            if (pago == 1 ) {
                metodopago = "Efectivo";
            }
            else if (pago == 2 ) {
                metodopago = "Tarjeta Credi/Debi";
            }

        System.out.println("------------ ");
        System.out.println("  THE CORRAL COFFEE");
        System.out.println("Orden a nombre de: " + nombredelcliente);
        System.out.println("Metodo de pago: " + metodopago);
        System.out.println("Su total a pagar es Q" + total);
        System.out.println("Gracias por su compra vuelva pronto :)");
        System.out.println("------------");
        }

    }
