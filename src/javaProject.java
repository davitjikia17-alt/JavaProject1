import java.util.Scanner;

public class javaProject {
    public static void main(String[] args){
        //creates scanner for program
        Scanner sc = new Scanner(System.in);

        // creates counter for false inputs and creates option choice
        int wrongInput = 0, option;


        do{
            // Asks user to input option
            System.out.println("The menu:");
            System.out.println("0. Exit.");
            System.out.println("1. Max Germain primes in range.");
            System.out.println("2. Dates and updates.");
            option = sc.nextInt();


            // Checks if chosen option is 1 and starts calculating Max Germain primes in range
            if (option == 1) {

                int start = 2, maxRange = 1000000;
                int min, max;


                // Continues asking user to enter min number till input is valid (if min >= 2 and min <= 1000000)
                do {
                    System.out.println("Enter min range (" + start + " up to " + maxRange + "):");
                    min = sc.nextInt();
                } while (min < start || min > maxRange);


                // Continues asking user to enter max number till input is valid (if max >= min and max <= 1000000+min)
                do {
                    System.out.println("Enter max range (" + min + " up to " + (maxRange + min) + "):");
                    max = sc.nextInt();
                } while (max < min || max > maxRange + min);


                // creates variables for number's Germain length, and it's best starter with value of 0
                int maxChain = 0, bestStarter = 0;


                //finds maximum value of Germain number's length
                for (int starterNum = min; starterNum <= max; starterNum++){

                    //Checks if starter itself is prime number
                    boolean isStarterPrime = true;
                    for (int num = 2; num * num <= starterNum; num++){
                        if (starterNum % num == 0){
                            isStarterPrime = false;
                            break;
                        }
                    }

                    //Skips actions if starter number isn't prime
                    if (!isStarterPrime){
                        continue;
                    }

                    //creates Germain length counter with value of 0 and temporary variable starting at starterNum
                    int countPrime = 0;
                    long temp = starterNum;

                    //counts length of Germain number
                    while (true){
                        temp = temp * 2 +1;

                        boolean isPrime = true;
                        for (long num  = 2; num * num <= temp; num++){
                            if (temp % num == 0){
                                isPrime = false;
                                break;
                            }
                        }

                        if (isPrime){
                            countPrime += 1;
                        }
                        else
                            break;

                    }

                    //sets better starter number for Germain number with longer Germain streak
                    if (maxChain < countPrime){
                        maxChain = countPrime;
                        bestStarter = starterNum;
                    }
                }

                //Prints the final result to the console
                if (maxChain == 0){
                    System.out.println("No Germain numbers in range " + min + " to " + max + ".");
                }
                else {
                    System.out.println("Max level Germain number in range " + min + " to " + max + " is "
                            + bestStarter + " in level " + maxChain + ":");


                    long current = bestStarter;
                    for (int num = 1; num <= maxChain; num++) {
                        long next = current * 2 + 1;
                        System.out.println(num + ") " + current + " is prime and " + next + " is prime.");
                        current = next;
                    }

                    System.out.println(current + " is prime but " + (current * 2 + 1) + " is not prime....");
                }
            }




            // Checks if chosen option is 2 and starts calculating Dates and updates
            else if (option == 2){

                int day, month, year;
                boolean validDate;

                //Starts asking user, date till it's valid
                do{
                    validDate = true;

                    System.out.println("Please enter day month and year (spaces or enter between them):");
                    day = sc.nextInt();
                    month = sc.nextInt();
                    year = sc.nextInt();

                    //checks if entered date is valid
                    if ((day <= 31 && day >= 1) && (month <= 12 && month >= 1) && (year <= 9999 && year >= 0)){

                        //creates boolean variable for leap year
                        boolean isLeap = (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0));

                        //if entered month is February, and it is leap year checks if entered day is valid
                        if ((month == 2 && isLeap) && day > 29)
                            validDate = false;

                        //if entered month is February, and it isn't leap year checks if entered day is valid
                        else if ((month == 2 && !isLeap) && day > 28)
                            validDate = false;

                        //checks if month ends with 30, entered day is valid
                        else if ((month == 4 || month == 6 || month == 9 || month == 11) && day > 30){
                            validDate = false;
                        }

                    }
                    //checks if date is invalid
                    else
                        validDate = false;


                }while (!validDate);

                //creates string variables for day, month, year
                String dayStr, monthStr, yearStr;

                //sets UI better, if day is less than 10 prints with 0 before date of day
                if (day < 10)
                    dayStr = "0" + day;
                else
                    dayStr = "" + day;


                //sets UI better, if month is less than 10 prints with 0 before date of month
                if (month < 10)
                    monthStr = "0" + month;
                else
                    monthStr = "" + month;


                //sets UI better, makes sure number fits in 4 digits if it's not 4-digit number
                if (year < 10)
                    yearStr = "000" + year;
                else if (year < 100)
                    yearStr = "00" + year;
                else if (year < 1000)
                    yearStr = "0" + year;
                else
                    yearStr = "" + year;

                System.out.println("The original date: " + dayStr + "." + monthStr + "." + yearStr);


                //creates variables for multiplier (-10), step (trash), starter point (-1),
                // stepper counter (0) and max days in month (trash)
                long multiply = -10, start = -1;
                long step, stepCount = 0;
                int maxDays;

                //starts to calculate Dates and Updates till date is valid
                do{
                    //sets value for the step
                    step = multiply * start;

                    //while stepper > 0 and stepper not equal to stepper counter
                    //continues calculating updated date forward
                    while (step > 0 && step != stepCount){

                        //creates boolean variable for leap year and sets value (true or false)
                        boolean isLeap = (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0));

                        //if entered month is February, and it is leap year max days in month is 29
                        if (month == 2 && isLeap)
                            maxDays = 29;


                        //if entered month is February, and it isn't leap year max days in month is 28
                        else if (month == 2)
                            maxDays = 28;


                        //checks if max days in month is 30
                        else if (month == 4 || month == 6 || month == 9 || month == 11)
                            maxDays = 30;


                        //sets max days in month to 31
                        else
                            maxDays = 31;

                        //updates date forward, with value of steps 1
                        if (day < maxDays){
                            day++;
                        }
                        else if (day >= maxDays){
                            day = 1;
                            month ++;

                            if (month > 12){
                                month = 1;
                                year++;
                            }
                        }

                        //checks if forwarded date is valid (year <= 9999 and year >= 0 ) and if not breaks
                        if (year > 9999 || year < 0){
                            validDate = false;
                            break;
                        }
                        //stepper counter moves forward by one
                        stepCount++;
                    }


                    //while stepper < 0 and stepper not equal to stepper counter
                    //continues calculating updated date backwards
                    while (step < 0 && step != stepCount){

                        //updates date backward, with value of steps 1
                        if (day > 1){
                            day--;
                        }
                        else {
                           if (month == 1){
                               month = 12;
                               year--;
                           }
                           else
                               month--;


                           //creates boolean variable for leap year and sets value (true or false)
                           boolean isLeap = (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0));

                           //sets day value of maximum day date of February (29), if it is a leap year
                           if (month == 2 && isLeap)
                               day = 29;

                           //sets day value of maximum day of February (28), if it isn't a leap year
                           else if (month == 2)
                               day = 28;

                           //sets maximum day value of month to 30
                           else if (month == 4 || month == 6 || month == 9 || month == 11)
                               day = 30;

                           //sets maximum days value of month to 31
                           else
                               day = 31;


                           //checks if new date is valid (year <= 9999 and year >= 0 ) and if not breaks
                           if (year > 9999 || year < 0) {
                               validDate = false;
                                break;
                           }
                        }
                        //stepper counter moves backwards by one
                        stepCount--;
                    }

                    //adds a leading 0 if day is less than 10
                    if (day < 10)
                        dayStr = "0" + day;
                    else
                        dayStr = "" + day;


                    //adds a leading 0 if month is less than 10
                    if (month < 10)
                        monthStr = "0" + month;
                    else
                        monthStr = "" + month;


                    //sets UI better, makes sure number fits in 4 digits if it's not 4-digit number
                    if (year < 10)
                        yearStr = "000" + year;

                    else if (year < 100)
                        yearStr = "00" + year;

                    else if (year < 1000)
                        yearStr = "0" + year;

                    else
                        yearStr = "" + year;


                    //adds spaces to align the printed dates vertically
                    String space;
                    if (step == 10)
                        space = "        ";

                    else if (step == -100 || step == 1000)
                        space = "      ";

                    else if (step == -10000 || step == 100000)
                        space = "    ";

                    else
                        space = "  ";


                    //prints the updated date or "Invalid date." if updated date is invalid
                    if (!validDate){
                        if (step > 0)
                            System.out.println("Plus " + step + ":  Invalid date.");
                        else
                            System.out.println("Minus " + (step * -1) + ":  Invalid date.");
                    }

                    else{
                        if (step > 0)
                            System.out.println("Plus " + step + ":" + space + dayStr + "." + monthStr + "." + yearStr);
                        else
                            System.out.println("Minus " + (step * -1) + ":" + space + dayStr + "." + monthStr + "." + yearStr);
                    }

                    //resets values of starter and stepper counter
                    start = step;
                    stepCount = 0;

                }while (validDate);
            }


            // Checks if option choice isn't equal to 0 and if entered
            // option is invalid starts to count how many errors are entered
            else if (option != 0){
                wrongInput += 1;
            }

        //Exits program if option 0 is chosen or 5 invalid inputs are entered
        }while(wrongInput < 5 && option != 0 );


        // If too many invalid options are entered, prints a message for the user
        if(wrongInput == 5){
            System.out.println("Too many invalid inputs. Program finished.");
        }
        // If user choose to exit option, prints ending message
        else {
            System.out.println("You chose to end this program, bie bie.");
        }
    }
}