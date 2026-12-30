import java.util.ArrayList;
import java.util.Collection;

public class CollectionRunner {


    public static void main(String[] args) {

       /* Collection collection=new ArrayList();
        collection.add("yahoo");
        collection.add("baba");
        collection.add("babi");

        System.out.println(collection);*/


        Collection bangaloreRuralRegion = new ArrayList();

        Collection bangaloreUrbanRegion = new ArrayList();

        Collection bangaloreSouthRegion = new ArrayList();

        Collection bangaloreNorthRegion = new ArrayList();

        Collection bangaloreEastregion = new ArrayList();

        Collection bangaloreWestRegion = new ArrayList();


        bangaloreRuralRegion.add("Nelamangala");
        bangaloreRuralRegion.add("Dabaspete");
        bangaloreRuralRegion.add("Hosakote");

        bangaloreUrbanRegion.add("BTM layout");
        bangaloreUrbanRegion.add("Mejestic");



        Collection bangaloreRegion = new ArrayList();

        bangaloreRegion.addAll(bangaloreRuralRegion);

        bangaloreRegion.addAll(bangaloreSouthRegion);

        bangaloreRegion.addAll(bangaloreUrbanRegion);

        bangaloreRegion.addAll(bangaloreNorthRegion);

        bangaloreRegion.addAll(bangaloreEastregion);

        bangaloreRegion.addAll(bangaloreWestRegion);

        System.out.println(bangaloreRegion.size());

        System.out.println(bangaloreRuralRegion);

        System.out.println(bangaloreUrbanRegion);

        bangaloreUrbanRegion.remove("Mejestic");
        System.out.println(bangaloreUrbanRegion);

        boolean hasDabaspete = bangaloreRuralRegion.contains("Dabaspete");
        System.out.println(hasDabaspete);

        boolean hasBTMlayout = bangaloreUrbanRegion.contains("Madhugiri");
        System.out.println();

       /* bangaloreRuralRegion.contains("Hosakote");
        System.out.println(bangaloreRuralRegion);*/


    }
}
/*retainAll() task
add
addAll
contains
containsAll
isEmpty
remove
removeALl
clear
size

 */