class Solution {
    public String replaceDigits(String s) {
        StringBuilder s2 = new StringBuilder();
        for(int i = 1; i <= s.length() - 1; i += 2){   //loop to get digits at odd indices
            char digitChar = s.charAt(i);   // getting character at odd indices
            int digit = Character.getNumericValue(digitChar);   // converting it to numeric value
            int replace = s.charAt(i - 1) + digit;    // getting ascii value of (i-1)th + digit to get the ascii value of replace character 
            s2.append(s.charAt(i - 1)); // appending the char at i -1 to string builder
            s2.append((char)replace);  // appending the (char) replace ascii value 

        //    System.out.println((char)replace);
        }
        if(s.length() % 2 != 0){
            s2.append(s.charAt(s.length() - 1));     // if the length of the s is odd then explicitly appendig the last char of the string to the string builder
        }
        return s2.toString();
    }
}