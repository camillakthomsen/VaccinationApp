public class Vaccination{
    int vaccinationId;
    String vaccinationName;
    String dateGiven;
    String location;
    int borgerId;
    int staffId; 

    public Vaccination(int vaccinationId, String vaccinationName, String dateGiven, String location, int borgerId, int staffId){
        this.vaccinationId = vaccinationId;
        this.vaccinationName = vaccinationName; 
        this.dateGiven = dateGiven;
        this.location = location;
        this.borgerId = borgerId;
        this.staffId = staffId;
    }

    @Override
    public String toString(){
        return "Vaccination: " + vaccinationName + ", Dato for vaccination: " + dateGiven + ", lokation: " + location;
    }
}
