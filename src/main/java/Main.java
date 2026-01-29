import javax.xml.crypto.Data;

public class Main {
    public static void main(String[] args) {
        /*
        DataRetriever dataRetriever = new DataRetriever();
        Dish saladeVerte = dataRetriever.findDishById(1);
        System.out.println(saladeVerte);

        System.out.println("---------------------------------------------");
       Dish poulet = dataRetriever.findDishById(2);
        System.out.println(poulet);

        System.out.println("---------------------------------------------");
        Dish rizLegume = dataRetriever.findDishById(3);
        rizLegume.setPrice(100.0);
        Dish newRizLegume = dataRetriever.saveDish(rizLegume);
        System.out.println(newRizLegume); // Should not throw exception

        System.out.println("---------------------------------------------");

        Dish rizLegumeAgain = dataRetriever.findDishById(3);
       rizLegumeAgain.setPrice(null);
        Dish savedNewRizLegume = dataRetriever.saveDish(rizLegume);
       System.out.println(savedNewRizLegume); // Should throw exception

        System.out.println("---------------------------------------------");
        Ingredient laitue = dataRetriever.findIngredientById(1);
        System.out.println(laitue);
*/

        DataRetriever data = new DataRetriever();
        Order o = data.findOrderByReference("201");
        System.out.println(o);


    }
}
