class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] maps = new boolean[128][128];
        for(char[] m: mappings){
            maps[m[0]][m[1]] = true;
        }
        for(int i = 0;i<=s.length()-sub.length();i++){
            boolean flag = true;
            for(int j=0;j<sub.length();j++){
                char a = sub.charAt(j);
                char b = s.charAt(i+j);

                if(a==b || maps[a][b]){
                    continue;
                }
                    flag = false;
                    break;
            }
            if(flag) return true;
        }
        return false;

    }
}