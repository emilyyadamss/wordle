// import java.io.* ; 
import java.util.* ; 

class Main { 

    static Targets t = new Targets() ; 
    static String target = t.getTarget() ; 
    static Scanner input = new Scanner( System.in ) ; 
    
    public static void main(String[] args) 
    {
        target = target.toUpperCase() ; 
        int tries = 6 ; 
        int reverseTries = 0 ; 
        ArrayList<String[]> list = new ArrayList<String[]>() ;  
        HashSet<String> yellows = new HashSet<String>() ; 
        ArrayList<String> correctOrder = new ArrayList<String>() ; 


        // Setting blank rows before user guesses
        for( int i = 0 ; i < tries ; i++ ) 
        {
            list.add( new String[] { "_", "_", "_", "_", "_", "_" } ) ; 
            correctOrder.add( "_" ) ; 
        }

        System.out.println( "Welcome to the commandline Wordle game!" ) ; 
        System.out.println( "You will have 6 attempts to try to win." ) ; 

        while( tries > 0 )
        {
            System.out.print( "\nEnter your guess: " ) ; 
            String guess = input.nextLine() ;
            guess = guess.toUpperCase() ; 
            String[] current = list.get( reverseTries ) ;

            if( guess.length() > 6 )
            {
                System.out.println( "Too many letters. Enter a " + target.length() + " lettered word." ) ; 
                tries++ ; 
                continue ; 
            } 
            else if ( guess.length() < 6 )
            {
                System.out.println( "Not enough letters. Enter a " + target.length() + " lettered word." ) ; 
                tries++ ; 
                continue ; 
            }
            else if( !guess.matches( "[a-zA-Z]+") )
            {
                System.out.println( "Enter a word with only alphabetical numbers" ) ; 
                tries++ ; 
                continue ; 
            }

            if( target.equals( guess ) )
            { 
                System.out.println( "You won the game!\n" ) ; 
                System.exit( 0 ) ; 
            }
            System.out.println( "\nRemaining guesses: " + tries ) ; 
            correctOrder = updateGreen( correctOrder, target, guess ) ; 
            yellows = updateYellow( yellows, correctOrder, target, guess, tries ) ;
            System.out.println( " " ) ; 
            tries-- ; 
            reverseTries++ ; 
            setAttempts( guess, current ) ;
            //System.out.println( target ) ; 

            if( tries == 0 )
            {
                System.out.println( "\nYou lost the game :( " ) ; 
            }

            //testing 
            for( int i = 0 ; i < list.size() ; i++ ) 
            {
                for( int j = 0 ; j < list.get(i).length ; j++ )
                {
                    System.out.print( list.get(i)[j] + " " ) ;
                }
                System.out.println( " " ) ; 
            }
        }

    }
    
    public static ArrayList<String> updateGreen( ArrayList<String> order, String target, String guess ) 
    {

        for( int i = 0 ; i < target.length() ; i++ )
        {
            if( target.charAt(i) == guess.charAt(i) )
            {
                String temp = target.charAt(i) + "" ; 
                order.set( i, temp) ; 
            }
        }

        //testing 
        System.out.print( "Correct placements:  " ) ; 
        for( String o : order )
        {
            System.out.print( o + " " ) ; 
        }
        return order ; 
    }

    public static void setAttempts( String guess, String[] arr ) 
    {   
        for( int i = 0 ; i < guess.length() ; i++ ) 
        {
            String temp = guess.charAt(i) + "" ;
            arr[i] = temp ; 
        } 
    }

    public static HashSet<String> updateYellow( HashSet<String> order, ArrayList<String> arr, String target, String guess, int tries ) 
    {
        for( int i = 0 ; i < guess.length() ; i++ )
        {
            String temp = guess.charAt(i) + "" ; 
            String temp2 = target.charAt(i) + "" ; 
            if ( target.contains( temp ) && ( !arr.contains( temp ) ) ) 
            {

                order.add( temp ) ; 
            }
        }
        //testing 
        System.out.print( "\nYellow placements:   " ) ; 
        if( order.isEmpty() ) 
        {
            System.out.print( ". . ." ) ; 
        }
        String sep = "" ; 
        for( String o : order )
        {
            System.out.print( sep + o ) ; 
            sep = ", " ; 
            
        }
        return order ; 
    }
}