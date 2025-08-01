import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Borger b1 = new Borger(1, "Camilla Thomsen", "030798-1XXX");
        b1.AddVaccines(new Vaccination(1, "Gul feber", "27/11/2021", "Herning", 1, 100));
        b1.AddVaccines(new Vaccination(3, "Hepatitis A", "05/06/2020", "København", 1, 102));
        b1.AddVaccines(new Vaccination(4, "Influenza", "14/03/2021", "Herning", 1, 100));
        b1.AddVaccines(new Vaccination(5, "HPV", "12/09/2018", "Silkeborg", 1, 104));

        Borger b2 = new Borger(2, "Jonas Torp", "040500-2XXX");
        b2.AddVaccines(new Vaccination(2, "Influenza", "15/10/2023", "Aarhus", 2, 101));
        b2.AddVaccines(new Vaccination(6, "Covid-19 Moderna", "22/04/2021", "Randers", 2, 100));
        b2.AddVaccines(new Vaccination(7, "Stivkrampe", "10/11/2020", "Aalborg", 2, 103));
        b2.AddVaccines(new Vaccination(8, "Hepatitis B", "08/01/2019", "Aarhus", 2, 102));

        Borger b3 = new Borger(2, "Rebecca Thomsen", "280900-1XXX");
        b3.AddVaccines(new Vaccination(2, "Influenza", "15/10/2023", "Aarhus", 2, 101));
        b3.AddVaccines(new Vaccination(6, "HPV", "22/04/2021", "Randers", 2, 100));
        b3.AddVaccines(new Vaccination(7, "Stivkrampe", "10/11/2020", "Aalborg", 2, 103));
        b3.AddVaccines(new Vaccination(8, "Hepatitis B", "08/01/2019", "Aarhus", 2, 102));

        List<Borger> borgerListe = new ArrayList<>();
        borgerListe.add(b1);
        borgerListe.add(b2);
        borgerListe.add(b3);

        new Start(borgerListe);

        VaccinationsHelper.findInfluenzaVacciner(borgerListe);
        VaccinationsHelper.findHPVVacciner(borgerListe);
    }
}
