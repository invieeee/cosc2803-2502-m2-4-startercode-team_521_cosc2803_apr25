package app;

/**
 * Class represeting a FlagQuality from the Studio Project database
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @editor David Eccles, 2025. email: david.eccles@rmit.edu.au 
 */
public class description {
   // Flag
   private String title;

   // Description
   private String desc;
      
   /**
    * Create flagQuality and set the fields
    **/


   public description( String title, String desc ) {
       this.title = title;
       this.desc = desc;
   }

  
   public String getTitle() {
      return title;
   }

   public String getDescription() {
      return desc;
   }
}
