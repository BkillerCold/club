import java.util.ArrayList;
/**
 * Store details of club memberships.
 * 
 * @author (your name) 
 * @version 7.0
 */
public class Club
{
    // Define any necessary fields here ...
    private ArrayList<Membership> members;
    /**
     * Constructor for objects of class Club
     */
    public Club()
    {
        // Initialise any fields here ...
        members = new ArrayList<>();
    }

    /**
     * Add a new member to the club's list of members.
     * @param member The member object to be added.
     */
    public void join(Membership member)
    {
        members.add(member);
    }

    /**
     * @return The number of members (Membership objects) in
     *         the club.
     */
    public int numberOfMembers()
    {
        return members.size();
    }
    public int joinedInMonth(int month)
    {
        if(month < 1 || month > 12){
            System.out.println("Error, between 0 and 12 please");
            return 0;
        }
        int count = 0;
        for(int i = 0; i < members.size(); i++){
            Membership m = members.get(i);
            if(m.getMonth() == month){
                count++;
            }
        }
        return count;
    }
    public ArrayList<Membership> purge(int month, int year)
    {
        ArrayList<Membership> purged = new ArrayList<>();
        if(month < 1 || month > 12){
            System.out.println("Error, between 0 and 12 please");
            return purged;
        }
        for(int i = 0; i < members.size();){
            Membership m = members.get(i);
            if(m.getMonth() == month && m.getYear() == year){
                purged.add(m);
                members.remove(m);
            }
            else{
                i++;
            }
        }
        return purged;
    }
}
