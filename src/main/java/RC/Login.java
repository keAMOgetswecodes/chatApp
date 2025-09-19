/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RC;

/**
 *
 * @author RC_Student_Lab
 */
class Login {
   
    private static String name1;
    private static String name2;
    private static String username;
    private static String password;
    private static String CellphoneNumber;
   
    //Check username
    public boolean checkUsername(String username){
        return username.length() <= 5 && username.contains("_");
    }
   
    //Check passoword complexity
        public boolean checkPasswordComplexity(String password) {
        boolean withLength = password.length() >= 8;
        boolean withUpperCase = password.matches(".*[A-Z].*");
        boolean hasNumbers = password.matches(".*[0-9].*");
        boolean withSpecialCharacters = password.chars().anyMatch(c-> !Character.isLetterOrDigit(c));
        return withLength && withUpperCase && hasNumbers && withSpecialCharacters;
       
        }
       
        //South African phone number
        public boolean checkCellphoneNumber(String number){
            return number.length() == 12 && number.startsWith("+27");
           
           
        }
       
        //Registration
        public String userRegistration(String firstName, String lastName, String username, String password, String number){
            if(!checkUsername(username)){
                return "Incorrect username. Username should have an underscore and should not exceed 5 characters ";
               
            }
            if(!checkPasswordComplexity(password)){
                return "Incorrect password. Password should have at least eight characters, a uppercase letter, a number and a special character";
               
            }
            if(!checkCellphoneNumber(number)){
                return "Invalid South African phone number ";
               
            }
            //Saved details
            this.username = username;
            this.password = password;
            this.checkCellphoneNumber(number);
            return "Successful Registration ";
           
            }
        //User login
        public boolean userLogin(String username, String password){
            return this.username != null && this.username.equals(username) && this.password.equals(password);
           
        }
        //Login Status
        public String returnLoginStatus(boolean loginSuccess){
            if(loginSuccess){
                return "Welcome " + name1 + name2 + username + " it's great to see you again. ";
            }else{
                return "Incorrect username or password, please try again. ";
            }
        }
                       
} 