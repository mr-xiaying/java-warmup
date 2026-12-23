//这个类用于学习java的string语法
//java里面的string具有不可变性，你要是s.toLowerCase()，会发现s并没有改变

import java.util.Locale;

public class StringDemo {
    /*常量池与比较（== vs .equals()）：
      写 String a = "java"; String b = "java"; 时，JVM 为了省内存，会把 "java" 放进字符串常量池，a 和 b 指向同一块地址。
      但只要是 new String("java") 或者运行时拼接出来的，就会在堆里开新地址。
      == 比较的是内存地址，.equals() 比较的才是字符串内容。在 Java 里判断字符串相等，一律用 .equals()。*/


    /*  s.length():字符的个数。注意是方法，所以有“（）”，数组才是.length
        s.isEmpty()：长度是否为 0（"" 为 true，"   " 为 false）。
        s.isBlank()（Java 11+）：是不是纯空白（"" 和 "   " 都为 true，清洗数据时非常常用）。
        s.charAt(i)：取第 i 个字符（等价于 C++ 的 s[i]，Java 字符串不能用 []）。
        */

    /* s1.equals(s2) / s1.equalsIgnoreCase(s2)：区分/忽略大小写的内容比较。
     *  s.contains("abc")：是否包含子串。
     *  s.indexOf("x")：第一次出现的下标，找不到返回 -1。
     *  s.substring(start, end)：截取 [start, end)，左闭右开。特别注意：第二个参数是结束下标，不是 C++ substr(pos, len) 的长度。
     *  s.toLowerCase() / s.toUpperCase()：转小写/大写。
     *  s.replace("a", "b")：普通字符串替换。
     *  s.replaceAll("正则", "b")：按正则替换。例如 replaceAll("[^a-z\\s]", "") 意思是“把除了小写字母和空白以外的字符全删掉”。
     * */

    /*3. 性能关键：StringBuilder
         因为在 for 循环里用 + 拼字符串会不断创建临时对象（复杂度退化到 $O(n^2)$），
         凡是涉及循环拼接或频繁修改字符串的场景，统一用可变的 StringBuilder：
         创建：StringBuilder sb = new StringBuilder();
         追加：sb.append("hello").append("-");（支持链式调用）
         转回：sb.toString();
    * */

    /*切分
      s.split("\\s+")：按“一个或多个连续空白字符”切分，返回 String[] 数组。
    * */

    public static void main(String[] args) {
        /*String s1= "java";
        String s2= "java";
        String s3= new String("java");

        System.out.println(s1==s2);
        System.out.println(s1==s3);
        System.out.println(s1.equals(s3));
    }*/
        String raw = "  Hello,   Java World! 2026  ";
        String[] words=  raw.toLowerCase().replaceAll("[^a-z\\s]", "").trim().split("\\s+");

        StringBuilder sb= new StringBuilder();
        for(int i= 0;i< words.length;i++){
           sb.append(words[i]);
           if(i< words.length-1){
               sb.append('-');
           }
        }
        System.out.println(sb);


    }
}