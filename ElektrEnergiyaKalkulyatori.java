import java.util.Scanner;

public class ElektrEnergiyaKalkulyatori {

    static class IsteMolchi {
        String ism;
        double eskiKorsatkich;
        double yangiKorsatkich;
        double sarf;
        double tolov;

        IsteMolchi(String ism, double eskiKorsatkich,
                   double yangiKorsatkich, double tarif) {
            this.ism = ism;
            this.eskiKorsatkich = eskiKorsatkich;
            this.yangiKorsatkich = yangiKorsatkich;
            this.sarf = yangiKorsatkich - eskiKorsatkich;
            this.tolov = sarf * tarif;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("     ELEKTR ENERGIYASI TO'LOV KALKULYATORI");
        System.out.println("==========================================");

        int soni;
        do {
            System.out.print("Iste'molchilar sonini kiriting: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Xato! Butun son kiriting: ");
                scanner.next();
            }
            soni = scanner.nextInt();
            if (soni <= 0) {
                System.out.println("Iste'molchilar soni 0 dan katta bo'lishi kerak.");
            }
        } while (soni <= 0);

        double tarif;
        do {
            System.out.print("1 kWh elektr energiyasi tarifini kiriting (so'm): ");
            while (!scanner.hasNextDouble()) {
                System.out.print("Xato! Raqam kiriting: ");
                scanner.next();
            }
            tarif = scanner.nextDouble();
            if (tarif <= 0) {
                System.out.println("Tarif 0 dan katta bo'lishi kerak.");
            }
        } while (tarif <= 0);

        scanner.nextLine(); // Qator oxirini o'qib olish
        IsteMolchi[] isteMolchilar = new IsteMolchi[soni];

        for (int i = 0; i < soni; i++) {
            System.out.println("\n--- " + (i + 1) + "-iste'molchi ---");

            System.out.print("Iste'molchi nomi yoki manzilini kiriting: ");
            String ism = scanner.nextLine();

            double eski;
            do {
                System.out.print("Hisoblagichning eski ko'rsatkichi (kWh): ");
                while (!scanner.hasNextDouble()) {
                    System.out.print("Xato! Raqam kiriting: ");
                    scanner.next();
                }
                eski = scanner.nextDouble();
                if (eski < 0) {
                    System.out.println("Ko'rsatkich manfiy bo'lishi mumkin emas.");
                }
            } while (eski < 0);

            double yangi;
            do {
                System.out.print("Hisoblagichning yangi ko'rsatkichi (kWh): ");
                while (!scanner.hasNextDouble()) {
                    System.out.print("Xato! Raqam kiriting: ");
                    scanner.next();
                }
                yangi = scanner.nextDouble();
                if (yangi < eski) {
                    System.out.println("Yangi ko'rsatkich eski ko'rsatkichdan kichik bo'lmasligi kerak.");
                }
            } while (yangi < eski);

            scanner.nextLine();
            isteMolchilar[i] = new IsteMolchi(ism, eski, yangi, tarif);
        }

        System.out.println("\n================ HISOBOT ================");
        System.out.printf("%-4s %-20s %12s %12s %12s %15s%n",
                "№", "Iste'molchi", "Eski", "Yangi", "Sarf (kWh)", "To'lov (so'm)");
        System.out.println("----------------------------------------------------------------------------");

        double jamiSarf = 0;
        double jamiTolov = 0;
        int engKopSarfIndex = 0;

        for (int i = 0; i < isteMolchilar.length; i++) {
            IsteMolchi item = isteMolchilar[i];

            System.out.printf("%-4d %-20s %12.2f %12.2f %12.2f %15.2f%n",
                    (i + 1), item.ism, item.eskiKorsatkich,
                    item.yangiKorsatkich, item.sarf, item.tolov);
    jamiSarf += item.sarf;
            jamiTolov += item.tolov;

            if (item.sarf > isteMolchilar[engKopSarfIndex].sarf) {
                engKopSarfIndex = i;
            }
        }

        System.out.println("----------------------------------------------------------------------------");
        System.out.printf("Jami sarflangan elektr energiyasi: %.2f kWh%n", jamiSarf);
        System.out.printf("Jami to'lov: %.2f so'm%n", jamiTolov);
        System.out.printf("Qo'llanilgan tarif: %.2f so'm/kWh%n", tarif);

        IsteMolchi engKop = isteMolchilar[engKopSarfIndex];
        System.out.println("\nEng ko'p elektr energiyasi sarflagan iste'molchi:");
        System.out.println("Nomi: " + engKop.ism);
        System.out.printf("Sarfi: %.2f kWh%n", engKop.sarf);
        System.out.printf("To'lovi: %.2f so'm%n", engKop.tolov);

        System.out.println("\nDastur muvaffaqiyatli yakunlandi!");
        scanner.close();
    }
}
