import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);
    Queue<ObjFastFood> cventas = new LinkedList<>();
    public void principal(){
        Metodos met = new Metodos();
        int opt = 0;
        Queue<ObjFastFood> cola = new LinkedList<>();
        boolean listmenu = true;
        while (listmenu) {
            System.out.println("bienvenido a fastfood");
            System.out.println("Nuestro menu: ");
            System.out.println("1. Ingresar venta");
            System.out.println("2. atender pedido");
            System.out.println("3. Mostrar pedidos pendientes");
            System.out.println("4. Mostrar pedidos atendidos");
            System.out.println("5. salir del programa: ");

            opt = met.Validarentero(sc);
            sc.nextLine();
            boolean rango = met.Validarrango(opt);
            if (!rango) {
                System.out.println("Por favor ingrese una opcion valida");
                continue;
            }
            switch (opt) {
                case 1:
                    cola.offer(met.Ingreseventa());
                    break;
                case 2:
                    cola = met.Despachar(cola);
                break;
                case 3:
                    met.Mostrarpendientes(cola);
                    break;
                case 4:
                    met.Turnosatendidos();
                break;
                case 5:
                    System.out.println("Gracias por usar nuestro sistema");
                    listmenu = false;
                    break;
                default:
                    break;
            }
        }
    }

    public int Validarentero(Scanner sc){
        int num = 0;
        while (!sc.hasNextInt()) {
            System.out.println("Por favor ingrese una opcion valida");
            sc.next();
        }
        num = sc.nextInt();
        return num;
    }

    public boolean Validarrango(int num){
        if (num < 1 || num > 5) {
            return false;
        }
        return true;
    }

    public ObjFastFood Ingreseventa(){
        Metodos met = new Metodos();
        ObjFastFood o = new ObjFastFood();
        System.out.println("Ingrese el nombre del cliente");
        o.setNombre_cliente(sc.nextLine());
        System.out.println("Ingrese el tipo de comida");
        System.out.println("1. perro");
        System.out.println("2. hamburguesa");
        System.out.println("3. perro suizo");
        System.out.println("4. perra");
        System.out.println("5. pizza");
        o.setTipo(met.Validarentero(sc));
        sc.nextLine();
        System.out.println("Ingrese el tamaño");
        System.out.println("1. grande");
        System.out.println("2. mediano");
        System.out.println("3. pequeño");
        o.setTamano(met.Validarentero(sc));
        sc.nextLine();
        System.out.println("ingrese el precio");
        o.setPrecio(sc.nextDouble());
        sc.nextLine();
        return o;
    }

    public Queue<ObjFastFood> Despachar(Queue<ObjFastFood> co){
        if (co.isEmpty()) {
            System.out.println("No hay nuevos pedidos para despachar");
            System.out.println("---------------------");
            return co;
        }
        System.out.println("El siguiente pedido es para: " + co.peek().getNombre_cliente());
        System.out.println("Despachando pedido...");
        cventas.offer(co.remove());
        return co;
    }

    public void Mostrarpendientes(Queue<ObjFastFood> co) {
        if (co.isEmpty()) {
            System.out.println("No hay pedidos pendientes");
            System.out.println("---------------------");
            return;
            
        }else{
            System.out.println("Pedidos pendientes: ");
            System.out.println("---------------------");
        }
        for (ObjFastFood o : co) {
            System.out.println("Nombre del cliente: " + o.getNombre_cliente());
            System.out.println("");
            switch (o.getTipo()) {
                case 1:
                    System.out.println("Tipo: perro");
                    break;
                case 2:
                    System.out.println("Tipo: hamburguesa");
                    break;
                case 3:
                    System.out.println("Tipo: perro loco");
                    break;
                case 4:
                    System.out.println("Tipo: perra");
                    break;
                case 5:
                    System.out.println("Tipo: pizza");
                    break;
                default:
                    break;
            }
            switch (o.getTamano()) {
                case 1:
                    System.out.println("Tamaño: grande");
                    break;
                case 2:
                    System.out.println("Tamaño: mediano");
                    break;
                case 3:
                    System.out.println("Tamaño: pequeño");
                    break;
                default:
                    break;
            }
            System.out.println("Precio: " + o.getPrecio());
            System.out.println("---------------------");
        }
    }

    public void Turnosatendidos(){
        if (cventas.isEmpty()) {
            System.out.println("No se han atendido pedidos");
            System.out.println("---------------------");
            return;
        }else{
            System.out.println("Pedidos atendidos: ");
            System.out.println("---------------------");
        }
        for (ObjFastFood o : cventas) {
            System.out.println("Nombre del cliente: " + o.getNombre_cliente());
            switch (o.getTipo()) {
                case 1:
                    System.out.println("Tipo: perro");
                    break;
                case 2:
                    System.out.println("Tipo: hamburguesa");
                    break;
                case 3:
                    System.out.println("Tipo: perro suizo");
                    break;
                case 4:
                    System.out.println("Tipo: perra");
                    break;
                case 5:
                    System.out.println("Tipo: pizza");
                    break;
                default:
                    break;
            }
            switch (o.getTamano()) {
                case 1:
                    System.out.println("Tamaño: grande");
                    break;
                case 2:
                    System.out.println("Tamaño: mediano");
                    break;
                case 3:
                    System.out.println("Tamaño: pequeño");
                    break;
                default:
                    break;
            }
            System.out.println("Precio: " + o.getPrecio());
            System.out.println("---------------------");
        }
    }
}