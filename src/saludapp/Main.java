package saludapp;

import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Map<String, Paciente> pacientes = new HashMap<>();
    static Map<String, Medico> medicos = new HashMap<>();
    static List<ServicioAtencion> atenciones = new ArrayList<>();

    static CentroSalud hospital = new Hospital("Hospital San José", 3);
    static CentroSalud clinica = new Clinica("Clínica La Esperanza");
    static CentroSalud puesto = new PuestoSalud("Puesto de Salud Rural");

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE ATENCIÓN EN SALUD ===");
            System.out.println("1. CRUD Paciente");
            System.out.println("2. CRUD Médico");
            System.out.println("3. Registrar Atención");
            System.out.println("4. Consultas");
            System.out.println("5. Listar todas las Atenciones");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> menuPacientes();
                case 2 -> menuMedicos();
                case 3 -> registrarAtencion();
                case 4 -> menuConsultas();
                case 5 -> atenciones.forEach(System.out::println);
            }
        } while (opcion != 0);
    }

    // ------------------ CRUD Paciente ------------------
    static void menuPacientes() {
        System.out.println("1. Crear Paciente");
        System.out.println("2. Ver Pacientes");
        System.out.println("3. Actualizar Paciente");
        System.out.println("4. Eliminar Paciente");
        int op = sc.nextInt(); sc.nextLine();

        switch (op) {
            case 1 -> {
                System.out.print("Código: "); String cod = sc.nextLine();
                System.out.print("Nombres: "); String nom = sc.nextLine();
                System.out.print("Apellidos: "); String ape = sc.nextLine();
                System.out.print("Dirección: "); String dir = sc.nextLine();
                pacientes.put(cod, new Paciente(cod, nom, ape, dir));
            }
            case 2 -> pacientes.values().forEach(System.out::println);
            case 3 -> {
                System.out.print("Código a actualizar: "); String cod = sc.nextLine();
                if (pacientes.containsKey(cod)) {
                    System.out.print("Nueva dirección: "); String dir = sc.nextLine();
                    pacientes.get(cod).setDireccion(dir);
                } else System.out.println("Paciente no encontrado.");
            }
            case 4 -> {
                System.out.print("Código a eliminar: "); String cod = sc.nextLine();
                pacientes.remove(cod);
            }
        }
    }

    // ------------------ CRUD Médico ------------------
    static void menuMedicos() {
        System.out.println("1. Crear Médico");
        System.out.println("2. Ver Médicos");
        System.out.println("3. Actualizar Médico");
        System.out.println("4. Eliminar Médico");
        int op = sc.nextInt(); sc.nextLine();

        switch (op) {
            case 1 -> {
                System.out.print("Código: "); String cod = sc.nextLine();
                System.out.print("Nombres: "); String nom = sc.nextLine();
                System.out.print("Apellidos: "); String ape = sc.nextLine();
                System.out.print("Registro Profesional: "); String reg = sc.nextLine();
                medicos.put(cod, new Medico(cod, nom, ape, reg));
            }
            case 2 -> medicos.values().forEach(System.out::println);
            case 3 -> {
                System.out.print("Código a actualizar: "); String cod = sc.nextLine();
                if (medicos.containsKey(cod)) {
                    System.out.print("Nuevo registro profesional: "); String reg = sc.nextLine();
                    medicos.get(cod).setRegistroProfesional(reg);
                } else System.out.println("Médico no encontrado.");
            }
            case 4 -> {
                System.out.print("Código a eliminar: "); String cod = sc.nextLine();
                medicos.remove(cod);
            }
        }
    }

    // ------------------ Registrar Atención ------------------
    static void registrarAtencion() {
        System.out.print("Código Paciente: "); String cp = sc.nextLine();
        System.out.print("Código Médico: "); String cm = sc.nextLine();
        if (!pacientes.containsKey(cp) || !medicos.containsKey(cm)) {
            System.out.println("Paciente o Médico no encontrado.");
            return;
        }
        Paciente p = pacientes.get(cp);
        Medico m = medicos.get(cm);

        System.out.println("Centro: 1. Hospital  2. Clínica  3. Puesto Salud");
        int c = sc.nextInt(); sc.nextLine();
        CentroSalud centro = switch (c) {
            case 1 -> hospital;
            case 2 -> clinica;
            case 3 -> puesto;
            default -> hospital;
        };

        System.out.println("Servicio: 1. Consulta Externa  2. Urgencias  3. Vacunación");
        int tipo = sc.nextInt(); sc.nextLine();
        System.out.print("Motivo: "); String motivo = sc.nextLine();

        ServicioAtencion sa = switch (tipo) {
            case 1 -> new ConsultaExterna(motivo, p, m, centro);
            case 2 -> new Urgencias(motivo, p, m, centro);
            case 3 -> new Vacunacion(motivo, p, m, centro);
            default -> null;
        };

        if (sa != null) {
            atenciones.add(sa);
            System.out.println("Atención registrada: " + sa);
        }
    }

    // ------------------ Consultas ------------------
    static void menuConsultas() {
        System.out.println("1. Por Paciente");
        System.out.println("2. Por Médico");
        System.out.println("3. Por Centro");
        int op = sc.nextInt(); sc.nextLine();

        switch (op) {
            case 1 -> {
                System.out.print("Código Paciente: "); String cp = sc.nextLine();
                atenciones.stream().filter(a -> a.getPaciente().getCodigo().equals(cp))
                        .forEach(System.out::println);
            }
            case 2 -> {
                System.out.print("Código Médico: "); String cm = sc.nextLine();
                atenciones.stream().filter(a -> a.getMedico().getCodigo().equals(cm))
                        .forEach(System.out::println);
            }
            case 3 -> {
                System.out.println("Centro: 1. Hospital  2. Clínica  3. Puesto Salud");
                int c = sc.nextInt(); sc.nextLine();
                CentroSalud centro = switch (c) {
                    case 1 -> hospital;
                    case 2 -> clinica;
                    case 3 -> puesto;
                    default -> hospital;
                };
                atenciones.stream().filter(a -> a.getCentro().equals(centro))
                        .forEach(System.out::println);
            }
        }
    }
}
