class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append("#".concat(String.valueOf(str.length())).concat("#").concat(str));
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> strList = new ArrayList();

        for(int i=0; i<str.length(); i++){
            if(str.charAt(i) == '#'){
                int j = str.indexOf('#',i+1);

                int length = Integer.parseInt(str.substring(i+1,j));
                strList.add(str.substring(j+1,j+length+1));
                i = j+length;
            }
        }

        return strList;
    }
}
