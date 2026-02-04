//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Verwendung Cloth--------------------------------------------
        Cloth myCloth = Cloth.PULLOVER;
        System.out.println("Ich trage heute: "+myCloth);

        //Verwendung City----------------------------------------------
        City location = City.HEIDELBERG;

        if(location == City.KARLSRUHE){
            System.out.println("Da wohne ich, die Stadt hat "
                    + location.getPopulation()+ " Einwohner");
        }
        else if(location == City.HEIDELBERG){
            System.out.println("Da arbeite ich, die Stadt hat "
                    + location.getPopulation()+ " Einwohner");
        }
    }
}