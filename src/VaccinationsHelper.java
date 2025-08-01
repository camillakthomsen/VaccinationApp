import java.util.List;

public class VaccinationsHelper {
    public static void findInfluenzaVacciner(List<Borger> borgere){
        System.out.println("Borgere med Influenza vaccine:");
        for (Borger b : borgere){
            for (Vaccination v : b.vaccinationer) {
                if (v.vaccinationName.equalsIgnoreCase("Influenza")) {
                    System.out.println("- " + b.borgerName + " (" + v.dateGiven + ", " + v.location + ")");
                    break; // vi viser kun borgeren én gang
                }
            }
        }
    }

    public static void findHPVVacciner(List<Borger> borgere){
        System.out.println("Borgere med HPV vaccine:");
        for (Borger b : borgere){
            for (Vaccination v : b.vaccinationer) {
                if (v.vaccinationName.equalsIgnoreCase("HPV")) {
                    System.out.println("- " + b.borgerName + " (" + v.dateGiven + ", " + v.location + ")");
                    break; // vi viser kun borgeren én gang
                }
            }
        }
    }
    
}
