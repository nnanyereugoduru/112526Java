public class passwordChecker {
    public static void main(String[] args) {
      Password a = new Password("mY12xt0@");
      System.out.println(a.isValid());
      a.Scrambler();
      System.out.println(a.toString());
      System.out.print(a.deScramble());     
    }
}

class Password {
    private String password;
    private final static int scrambleNumber = (int)(Math.random()*100);
    public Password() {
        this.password = "placeholder";
    }
    public Password(String a){
        this.password = a;
    }
    @Override 
    public String toString(){
        return password;
    }
    public boolean isValid(){
        boolean hasUpper = false;
        boolean hasNumber = false;
        boolean hasLower = false;
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9 ].*");

        for (char i : password.toCharArray()){
            if (Character.isUpperCase(i)){hasUpper = true;}

            if (Character.isLowerCase(i)){hasLower = true;}
            
            if (Character.isDigit(i)){hasNumber = true;}
        }
        return hasLower && hasNumber && hasUpper && hasSpecial;
    }
   
    public void Scrambler(){
        StringBuilder a =  new StringBuilder(password.length());
        
        for (char i : password.toCharArray()){
            a.append((char)(i + scrambleNumber));   
        }
        password = a.toString();   
    }
    public String deScramble(){
        StringBuilder z = new StringBuilder(password.length());  
        for (char i : password.toCharArray()){
        z.append((char)(i - scrambleNumber));
        }
        return z.toString();
    }
    public int showScrambleValue(){
        return scrambleNumber;
    }
}

