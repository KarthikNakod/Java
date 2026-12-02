abstract class EnergySource{
int SourceID;
String SourceName;
double EnergyGenerated;

abstract double calculateEfficiency();
}

class SolarEnergy extends EnergySource{
SolarEnergy(int id, String name, double energy){
SourceID = id;
SourceName = name;
EnergyGenerated = energy;
}
double calculateEfficiency(){
return (EnergyGenerated/5000)*100;
}
}

class WindEnergy extends EnergySource{
WindEnergy(int id, String name, double energy){
SourceID = id;
SourceName = name;
EnergyGenerated = energy;
}
double calculateEfficiency(){
return (EnergyGenerated/8000)*100;
}
}

class Main{
public static void main(String[] args){
SolarEnergy solar = new SolarEnergy(199, "Solartech", 1420);

System.out.println("Solar Energy details :");
System.out.println("Source ID :"+solar.SourceID);
System.out.println("Source Name :"+solar.SourceName);
System.out.println("Energy Generated :"+solar.EnergyGenerated+" kWh");
System.out.println("Efficiency :" + solar.calculateEfficiency()+"%");

System.out.println();

WindEnergy wind = new WindEnergy(9019, "Windmill", 3085);

System.out.println("Wind Energy details :");
System.out.println("Source ID :"+wind.SourceID);
System.out.println("Source Name :"+wind.SourceName);
System.out.println("Energy Generated :"+wind.EnergyGenerated+" kWh");
System.out.println("Efficiency :" + wind.calculateEfficiency()+"%");

System.out.println();

EnergySource source;
source = solar;

System.out.println("Dynamic method dispatch - Efficiency :"+source.calculateEfficiency()+"%");

source = wind;

System.out.println("Dynamic method dispatch - Efficiency :"+source.calculateEfficiency()+"%");
}
}

