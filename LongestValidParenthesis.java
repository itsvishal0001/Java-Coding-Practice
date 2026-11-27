public class LongestValidParenthesis {
	public static void main(String[] args) {
		   String s = ")()())";
	        System.out.println("Longest valid parenthesis: "+longestValidParenthesis(s));	
	}
	public static int longestValidParenthesis(String s) {
		  int open = 0;
	        int close = 0;
	        int maxLen = 0;
	        // left to right
	        for(int i=0;i<s.length();i++){
	            char ch = s.charAt(i);
	            if(ch =='('){
	                open++;
	            }else{
	                close++;
	            }
	            // check for valid or invalid case
	            if(close>open){
	                //Invalid -> Reset
	                close =0;
	                open = 0;
	            }else if(close == open){
	                maxLen = Math.max(maxLen, 2*close);
	            }
	        }
	            open = 0;
	            close = 0;
	        //Right to left
	        for(int i=s.length()-1; i>=0;i--){
	            char ch = s.charAt(i);
	            if(ch==')'){
	                close++;
	            }else{
	                open++;
	            }
	            // Check for valid or invalid case
	            if(open>close){
	                //Invalid -> Reset
	                close =0;
	                open = 0;
	            }else if(open == close){
	                maxLen = Math.max(maxLen, 2*open);
	            }
	        }
	        return maxLen;
	}

}