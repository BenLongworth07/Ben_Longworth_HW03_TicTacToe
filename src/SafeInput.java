import java.util.Scanner;

public class SafeInput
{
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }
    public static int getInt(Scanner pipe, String prompt)
    {
        int number = 0;
        boolean valid = false;
        String trash = "";
        do
        {
            System.out.println(prompt);
            if (pipe.hasNextInt())
            {
                number = pipe.nextInt();
                valid = true;
                pipe.nextLine();
            }
            else
            {
                trash = pipe.nextLine();
            }
        } while (valid==false);
        return number;
    }
    public static double getDouble(Scanner pipe, String prompt)
    {
        double number = 0;
        boolean valid = false;
        String trash = "";
        do {
            System.out.println(prompt);
            if (pipe.hasNextDouble()) {
                number = pipe.nextDouble();
                valid = true;
                pipe.nextLine();
            } else {
                trash = pipe.nextLine();
            }
        } while (valid == false);
        return number;
    }
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int number = 0;
        boolean valid = false;
        String trash = "";
        do
        {
            System.out.println(prompt + " [" + low + "-" + high + "]");
            if (pipe.hasNextInt())
            {
                number = pipe.nextInt();
                pipe.nextLine();
                if (number >= low && number <= high)
                {
                    valid = true;
                }
            }
            else
            {
                trash = pipe.nextLine();
            }
        } while (valid==false);
        return number;
    }
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double number = 0;
        boolean valid = false;
        String trash = "";
        do
        {
            System.out.println(prompt + " [" + low + "-" + high + "]");
            if (pipe.hasNextDouble())
            {
                number = pipe.nextDouble();
                pipe.nextLine();
                if (number >= low && number <= high)
                {
                    valid = true;
                }
            }
            else
            {
                trash = pipe.nextLine();
            }
        } while (valid==false);
        return number;
    }
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String input = "";
        boolean valid = false;
        boolean answer = false;
        do
        {
            System.out.println(prompt);
            input = pipe.nextLine();
            if (input.equalsIgnoreCase("yes")||input.equalsIgnoreCase("y"))
            {
                valid = true;
                answer = true;
            }
            else if (input.equalsIgnoreCase("no")||input.equalsIgnoreCase("n"))
            {
                valid = true;
                answer = false;
            }
        } while (valid == false);
        return answer;
    }
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String input = "";
        boolean valid = false;
        do
        {
            System.out.println(prompt);
            input = pipe.nextLine();
            if (input.matches(regEx))
            {
                valid = true;
            }
        } while (valid == false);
        return input;
    }
}