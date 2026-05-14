public class ConversorTempo {

    public static void formatarMinutos(int minutos){
        int horas = minutos / 60;
        int minutosRestantes = minutos - (horas * 60);

        System.out.println(horas + "h " + minutosRestantes + "min");
    }

}
