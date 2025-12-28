public class App {
    public static void main(String[] args) throws Exception {
        String[] meses ={
            "Enero", "Febrero", "Marzo", "Abril",
            "Mayo", "Junio", "Julio", "Agosto",
            "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        double[] temperaturas = new double[12];

        for(int i = 0; i < meses.length; i++){
            System.out.print("La temperatura media de "+ meses[i]+ ": ");
            temperaturas[i] = Double.parseDouble(System.console().readLine());
        }

        System.out.printf("%nDIAGRAMA DE BARRAS DE TEMPERATURAS%n");

        for(int i = 0; i < meses.length; i++){
            System.out.printf("%-12s: ", meses[i]);
            for(int j = 0; j < (int)temperaturas[i]; j++){
                System.out.print("*");
            }
            System.out.println(" ("+ temperaturas[i]+" ºC)");
        }
    }
}
