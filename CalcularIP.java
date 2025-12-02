import java.util.Scanner;

public class CalcularIP {
    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Ip e Mascara de rede. Ex: 192.168.255.250/24.");
        String ipmr = LER.next();

        String[] ipMascaraR = ipmr.split("/");

        int mr = Integer.parseInt(ipMascaraR[1]);
        String mrF = criarMascaraSR(mr);
        String mrI = criarMascaraSRI(mr);

        String enderecoR = descobrirER(ipBin(ipMascaraR[0]), mrF);
        System.out.println("Rede: " + enderecoR);
        
        String enderecoBc = descobrirBC(ipBin(ipMascaraR[0]), mrI);
        System.out.println("Broadcast: " + enderecoBc);

        String[] erPartes = enderecoR.split("\\.");
        int numPE = Integer.parseInt(erPartes[3]) + 1;
        String primeiroEndereçoIP = "";
        for (int i = 0; i < erPartes.length-1; i++) {
            primeiroEndereçoIP += erPartes[i] + '.';
        }
        primeiroEndereçoIP += numPE;

        String[] ebPartes = enderecoBc.split("\\.");
        int numUE = Integer.parseInt(ebPartes[3]) - 1;
        String ultimoEndereçoIP = "";
        for (int i = 0; i < ebPartes.length-1; i++) {
            ultimoEndereçoIP += ebPartes[i] + '.';
        }
        ultimoEndereçoIP += numUE;
        System.out.println("Hosts: de " + primeiroEndereçoIP + " a " + ultimoEndereçoIP);
        
    }

    public static String criarMascaraSR(int mr) {

        String[] mascaraSR = new String[4];
        String mascaraSRF = "";

        for (int i = 0; i < 4; i++) {
            mascaraSR[i] = "";
        }

        for (int i = 0; i < mr; i++) {
            mascaraSR[i/8] += "1";
        }

        for (int i = mr; i < 32; i++) {
            mascaraSR[i/8] += "0";
        }

        for (int i = 0; i < mascaraSR.length; i++) {
            if (i != mascaraSR.length-1) {
                mascaraSRF += mascaraSR[i] + ".";
            }else {
                mascaraSRF += mascaraSR[i];
            }
        }

        return mascaraSRF;
    }

    public static String criarMascaraSRI(int mr) {

        String[] mascaraSR = new String[4];
        String mascaraSRF = "";

        for (int i = 0; i < 4; i++) {
            mascaraSR[i] = "";
        }

        for (int i = 0; i < mr; i++) {
            mascaraSR[i/8] += "0";
        }

        for (int i = mr; i < 32; i++) {
            mascaraSR[i/8] += "1";
        }

        for (int i = 0; i < mascaraSR.length; i++) {
            if (i != mascaraSR.length-1) {
                mascaraSRF += mascaraSR[i] + ".";
            }else {
                mascaraSRF += mascaraSR[i];
            }
        }

        return mascaraSRF;
    }

    public static String ipBin(String ip) {
        String[] partes = ip.split("\\.");
        String ipBin = "";

        for (int i = 0; i < partes.length; i++) {

            int n = Integer.parseInt(partes[i]);

            // Converte para binário com 8 bits
            String bin = String.format("%8s", Integer.toBinaryString(n)).replace(' ', '0');

            if (i != partes.length-1) {
                ipBin += bin + ".";
            }else {
                ipBin += bin;
            }
        }

        return ipBin;
    }

    public static String descobrirER(String ipBin, String mr) {
        String er = "";

        for (int i = 0; i < 35; i++) {

            if ((ipBin.charAt(i) == '1') && (mr.charAt(i) == '1')) {
                er += '1';
            }else if((ipBin.charAt(i) == '.') && (mr.charAt(i) == '.')) {
                er += '.';
            } else{
                er += '0';
            }
        }

        String[] part = er.split("\\.");
        String erF = "";

        for (int i = 0; i < part.length; i++) {
            int numero = Integer.parseInt(part[i], 2);
            if (i<part.length-1) {
                erF += numero + ".";
            } else {
                erF += numero;
            }
        }

        return erF;
    }

    public static String descobrirBC(String ipBin, String mrI) {
        String bc = "";

        for (int i = 0; i < 35; i++) {

            if ((ipBin.charAt(i) == '1') || (mrI.charAt(i) == '1')) {
                bc += '1';
            }else if((ipBin.charAt(i) == '.') && (mrI.charAt(i) == '.')) {
                bc += '.';
            } else{
                bc += '0';
            }
        }

        String[] part = bc.split("\\.");
        String bcF = "";

        for (int i = 0; i < part.length; i++) {
            int numero = Integer.parseInt(part[i], 2);
            if (i<part.length-1) {
                bcF += numero + ".";
            } else {
                bcF += numero;
            }
        }

        return bcF;
    }

}
