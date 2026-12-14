package reto;

import java.util.Scanner;

public class Reto {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        int num1 = 0;
	        int num2 = 0;
	        int num3 = 0;

	        do {
	            System.out.println("------AITA MARI------");
	            System.out.println("Pulsa 1 para Iniciar sesion");
	            System.out.println("Pulsa 2 para registrarse");
	            System.out.println("Pulsa 3 para saber que es el Aita Mari");
	            System.out.println("Pulsa 4 para saber como actua el Aita Mari");
	            System.out.println("Pulsa 5 para salir");

	            if (sc.hasNextInt()) {
	                num1 = sc.nextInt();
	                sc.nextLine();
	            } else {
	                System.out.println("Introduce un numero valido.");
	                sc.nextLine();
	            }

	            switch (num1) {
	                case 1:
	                    String usUs;
	                    String contUs;
	                    do {
	                        System.out.print("Pon aqui tu usuario: ");
	                        usUs = sc.nextLine();
	                        System.out.print("Pon aqui tu contraseña: ");
	                        contUs = sc.nextLine();

	                        if (!usUs.equals("GrupoSeis") || !contUs.equals("1234")) {
	                            System.out.println("Usuario o contraseña incorrectos. Intentalo de nuevo.");
	                        }
	                    } while (!usUs.equals("GrupoSeis") || !contUs.equals("1234"));
	                    System.out.println("Sesión iniciada");

	                    do {
	                        System.out.println("-------MISIONES Y DONACIONES-------");
	                        System.out.println("Pulsa 1 si quieres apuntarte a una mision");
	                        System.out.println("Pulsa 2 si quieres ver las misiones que has hecho");
	                        System.out.println("Pulsa 3 si quieres donar dinero");
	                        System.out.println("Pulsa 4 si quieres donar ropa");
	                        System.out.println("Pulsa 5 si quieres donar comida");
	                        System.out.println("Pulsa 6 si quieres organizar un evento solidario");
	                        System.out.println("Pulsa 7 para cerrar sesión y volver al menú principal");

	                        if (sc.hasNextInt()) {
	                            num2 = sc.nextInt();
	                            sc.nextLine();
	                        } else {
	                            System.out.println("Opción no válida.");
	                            sc.nextLine();
	                        }

	                        switch (num2) {
	                            case 1:
	                                System.out.println("------MISIONES------");
	                                System.out.println("¿A qué misión te quieres apuntar?");
	                                System.out.println("Pulsa 1 para la misión del 15 de octubre del 2026");
	                                System.out.println("Pulsa 2 para la misión del 9 de enero del 2027");
	                                System.out.println("Pulsa 3 para volver al menú anterior");

	                                if (sc.hasNextInt()) {
	                                    num3 = sc.nextInt();
	                                    sc.nextLine();
	                                } else {
	                                    System.out.println("Opción no válida.");
	                                    sc.nextLine();
	                                    break;
	                                }

	                                switch (num3) {
	                                    case 1:
	                                        System.out.println("¡APUNTADO a la misión del 15/10/2026!");
	                                        break;
	                                    case 2:
	                                        System.out.println("¡APUNTADO a la misión del 09/01/2027!");
	                                        break;
	                                    case 3:
	                                        System.out.println("Volviendo al menú de misiones...");
	                                        break;
	                                    default:
	                                    	System.out.println("Opción de misión no válida.");
	                                        break;
	                                }
	                                break;

	                            case 2:
	                                System.out.println("No tienes misiones registradas aún.");
	                                break;
	                            case 3:
	                                System.out.println("Gracias por tu interés en donar dinero.");
	                                break;
	                            case 4:
	                                System.out.println("Gracias por tu interés en donar ropa.");
	                                break;
	                            case 5:
	                                System.out.println("Gracias por tu interés en donar comida.");
	                                break;
	                            case 6:
	                                System.out.println("Iniciando solicitud para evento solidario.");
	                                break;
	                            case 7:
	                                System.out.println("Cerrando sesión...");
	                                break;
	                            default:
	                                System.out.println("Opción no válida.");
	                                break;
	                        }
	                    } while (num2 != 7);
	                    break;

	                case 2:
	                    System.out.println("Registrarse:");
	                    String usR;
	                    String cont1R;
	                    String cont2R;
	                    String nom;
	                    String ap;
	                    String cor;
	                 
	                    	System.out.println("Pon aqui tu nombre");
	                    	nom = sc.nextLine();
	                    	System.out.println("Pon aqui tus apellidos");
	                    	ap = sc.nextLine();
	                    	System.out.println("Pon aqui tu correo");
	                    	cor = sc.nextLine();
	                    	System.out.println("Pon aqui tu usuario");
	                    	usR = sc.nextLine();

	                	 do { 
	                    	System.out.println("Pon aqui tu contraseña");
	                    	cont1R = sc.nextLine();
	                    	System.out.println("Repite tu contraseña");
	                    	cont2R = sc.nextLine();
	                    	 if (!cont1R.equals(cont2R)) {
	                             System.out.println("Las contraseñas no coinciden");
	                    	 }
	                     } while (!cont1R.equals(cont2R));
	                	 System.out.println("Registro realizado con exito");
	                	 do {
	                             System.out.println("-------MISIONES Y DONACIONES-------");
	                             System.out.println("Pulsa 1 si quieres apuntarte a una mision");
	                             System.out.println("Pulsa 2 si quieres ver las misiones que has hecho");
	                             System.out.println("Pulsa 3 si quieres donar dinero");
	                             System.out.println("Pulsa 4 si quieres donar ropa");
	                             System.out.println("Pulsa 5 si quieres donar comida");
	                             System.out.println("Pulsa 6 si quieres organizar un evento solidario");
	                             System.out.println("Pulsa 7 para cerrar sesión y volver al menú principal");

	                             if (sc.hasNextInt()) {
	                                 num2 = sc.nextInt();
	                                 sc.nextLine();
	                             } else {
	                                 System.out.println("Opción no válida.");
	                                 sc.nextLine();
	                             }

	                             switch (num2) {
	                                 case 1:
	                                     System.out.println("------MISIONES------");
	                                     System.out.println("¿A qué misión te quieres apuntar?");
	                                     System.out.println("Pulsa 1 para la misión del 15 de octubre del 2026");
	                                     System.out.println("Pulsa 2 para la misión del 9 de enero del 2027");
	                                     System.out.println("Pulsa 3 para volver al menú anterior");

	                                     if (sc.hasNextInt()) {
	                                         num3 = sc.nextInt();
	                                         sc.nextLine();
	                                     } else {
	                                         System.out.println("Opción no válida.");
	                                         sc.nextLine();
	                                         break;
	                                     }

	                                     switch (num3) {
	                                         case 1:
	                                             System.out.println("¡APUNTADO a la misión del 15/10/2026!");
	                                             break;
	                                         case 2:
	                                        	 System.out.println("¡APUNTADO a la misión del 09/01/2027!");
	                                             break;
	                                         case 3:
	                                             System.out.println("Volviendo al menú de misiones...");
	                                             break;
	                                         default:
	                                             System.out.println("Opción de misión no válida.");
	                                             break;
	                                     }
	                                     break;

	                                 case 2:
	                                     System.out.println("No tienes misiones registradas aún.");
	                                     break;
	                                 case 3:
	                                     System.out.println("Gracias por tu interés en donar dinero.");
	                                     break;
	                                 case 4:
	                                     System.out.println("Gracias por tu interés en donar ropa.");
	                                     break;
	                                 case 5:
	                                     System.out.println("Gracias por tu interés en donar comida.");
	                                     break;
	                                 case 6:
	                                     System.out.println("Iniciando solicitud para evento solidario.");
	                                     break;
	                                 case 7:
	                                	 System.out.println("Cerrando sesión...");
	                                     break;
	                                 default:
	                                     System.out.println("Opción no válida.");
	                                     break;
	                             }
	                         } while (num2 != 7);
	                   break;
	               
	                case 3:
	                    System.out.println("El Aita Mari es un buque pesquero transformado en barco de rescate humanitario.");
	                    break;
	                case 4:
	                    System.out.println("El Aita Mari rescata vidas en el mar Mediterráneo en situaciones de emergencia.");
	                    break;
	                case 5:
	                    System.out.println("Saliendo del programa");
	                    break;
	                default:
	                    System.out.println("Opción no válida. Introduce un número del 1 al 5.");
	                    break;
	            }
	        } while (num1 != 5);
	    }
	}