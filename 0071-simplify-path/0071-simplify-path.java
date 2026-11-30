class Solution {
    public String simplifyPath(String path) {
        StringBuilder sb=new StringBuilder();
        Deque<String>st=new ArrayDeque<>();
        String[]parts=path.split("/");
        for(String part:parts){
            if(part.isEmpty()){
                continue;
            }
            if(part.equals(".")){
                continue;
            }
            if(part.equals("..")&& st.isEmpty()){
                continue;
            }
            if(part.equals("..")&&!st.isEmpty()){
                st.pop();
            }
            else{
                st.push(part);
            }
        }
        if(st.isEmpty()){
            return "/";
        }
        else{
            
        
        while(!st.isEmpty()){
            sb.append("/");
            sb.append(st.removeLast());
            
        }
        }
        return sb.toString();
    }
}