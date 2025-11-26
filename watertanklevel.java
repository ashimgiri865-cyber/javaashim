
/**
 * Write a description of class watertanklevel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class watertanklevel
{


    public static void main(String[] args){
        int WaterLevel=900;
        System.out.println("The water level is="+WaterLevel);
        String message = (WaterLevel>=1000) ? "WARNING!!!!! The Water Level is high" : "Status : Normal";
        System.out.println(message);
    }

}