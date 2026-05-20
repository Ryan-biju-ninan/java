class string{
    public static void main(String[] agrs){
        String a = "JAVA";
        String b = "Java";
        System.out.println(a.equals(b));
        String c = "i am learning Javaprogramming";
        System.out.println(c.contains("Java"));
        // length(), charAt(index), toUpperCase(), toLowerCase()
        //equalsignoreCase(), startsWith(), endsWith()
        //indexOf(char), replace('a','o'), trim()(remove spaces from front and back)
        //substring()(can be a single or 2 index arguments)

        String str = "Apple,Banana,Mango";
        String fruits[] = str.split(",");
        for (int i = 0;i<3;i++){
            System.out.println(fruits[i]);
        }


        // Strings are immutable so StringBuilder was introduces
        StringBuilder sb = new StringBuilder("JAVA");
        sb.append(" PROGRAMMING");
        System.out.println(sb);
        // other functions are insert(), delete(), reverse() 
    }
}