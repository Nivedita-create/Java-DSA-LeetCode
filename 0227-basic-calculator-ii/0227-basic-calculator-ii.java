class Solution {
    public int calculate(String s) {
       Stack <Integer> stack = new Stack<>();
        s = s.trim();
       char operator = '+';
       int num = 0;
       for(int i = 0; i <s.length(); i++){
        char c = s.charAt(i);

         if(Character.isDigit(c)){
            num = num* 10 + (c-'0');
         }
         if(c == '+'|| c == '-'|| c == '*'|| c == '/' || i == s.length() - 1){
            if(operator == '+') stack.push(num);
            else if(operator == '-') stack.push(-num);
            else if(operator == '*') stack.push(stack.pop()*num);
            else if(operator == '/') stack.push(stack.pop()/num);
            num = 0;
            operator = c;

         }
       }
       int result = 0;
       while(!stack.isEmpty()){
        result += stack.pop();
       }
       return result;
        
    }
}