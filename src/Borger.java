import java.util.ArrayList;
import java.util.List;


public class Borger {
    int borgerId;
    String borgerName;
    String borgerCPR;
    List<Vaccination> vaccinationer;

    public Borger(int borgerId, String borgerName, String borgerCPR){
        this.borgerId = borgerId;
        this.borgerName = borgerName;
        this.borgerCPR = borgerCPR;
        this.vaccinationer = new ArrayList<>();
    }

    public void AddVaccines(Vaccination vaccination){
        vaccinationer.add(vaccination);
    }

    public void ShowVaccines(){
        System.out.println("Person: " + borgerName);
        for (Vaccination v : vaccinationer){
            System.out.println(v);
        }
    }

    @Override
    public String toString() {
        return borgerName;
    }


    //public void AddVaccines(Vaccination vaccination){
        //vaccinationer.add(vaccination);
        //VaccinationsApi.sendVaccinationToServer(borgerId, vaccination); // ← her bruges importen
    //}
}
