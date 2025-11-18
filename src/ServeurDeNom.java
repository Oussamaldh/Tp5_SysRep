public class ServeurDeNom {
    public static void main(String[] args) {
        try {
            

            String[] cmd = new String[] { "orbd", "-ORBInitialPort", "5000", "-ORBInitialHost", "localhost" };
            System.out.println("Starting orbd (Name Service) ...");
            java.lang.Runtime.getRuntime().exec(cmd);
            System.out.println("orbd started (check its console). This program will exit; keep orbd running.");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
