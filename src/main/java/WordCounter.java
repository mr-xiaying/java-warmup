import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    public  static void main(String[] args){
        String text = "Java is fast! java, Java; C++ is fast too. Learn Java, build AI gateway!";
        String[] words=  text.toLowerCase().replaceAll("[^a-z\\s]", "").trim().split("\\s+");

        HashMap<String,Integer> map= new HashMap<>();
        for(String w:words){
            map.put(w,map.getOrDefault(w,0)+1);
        }
        for(Map.Entry<String,Integer> entry:map.entrySet()){
            String s= entry.getKey();
            Integer v= entry.getValue();
            System.out.println(s+"->"+v);
        }
    }
}
