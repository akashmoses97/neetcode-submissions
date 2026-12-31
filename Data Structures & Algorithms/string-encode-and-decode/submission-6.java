class Solution {

    public String encode(List<String> strs) {
        int strLength = strs.toString().length();

        StringBuilder sb = new StringBuilder(strLength);
        for(String str : strs){
            sb.append(String.valueOf(str.length()).concat("#").concat(str));
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> strList = new ArrayList();

        for(int i=0; i<str.length(); ){
            int len = 0;
            char ch;

            while((ch = str.charAt(i++)) != '#'){
                len = len*10 + (ch - '0');
            }

            int end = i+len;
            strList.add(str.substring(i,end));
            i = end;
        }

        return strList;
    }
}
