package org.example;

public class StringComparator {
    public int compare(String str1, String str2){
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        int maxLength = (str1.length() > str2.length()) ? str1.length() : str2.length();
        for(int i = 0; i < maxLength; i++){
            if((int) str1.charAt(i) > (int) str2.charAt(i)){
                return 1;
            }
            if((int) str1.charAt(i) < (int) str2.charAt(i)){
                return -1;
            }
        }
        if(str1.length() > str2.length()){
            return -1;
        }else if(str1.length() < str2.length()){
            return 1;
        }else{
            return 0;
        }
    }
}
