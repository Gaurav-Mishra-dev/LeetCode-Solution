class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(int i =0;i<s.length();i++){
            char curr = s.charAt(i);
            st.push(curr);

            if(st.size()>=2){
                char top = st.pop();
                char sec = st.pop();

                if(Math.abs(top-sec)==1 || Math.abs(top-sec) == 25 ){
                    }
                    else{
                        st.push(sec);
                        st.push(top);
                }
            }
            }
            StringBuilder sb =new StringBuilder();
            for(char c : st){
                sb.append(c);
        }
        return sb.toString();
    }
}