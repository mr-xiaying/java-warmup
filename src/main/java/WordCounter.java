import java.util.HashMap;

public class WordCounter {
    public  static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("java",1);
        map.put("java",map.getOrDefault("java",-1)+1);

        int count= map.get("java");
        int count2= map.getOrDefault("xxx",-1);

        System.out.println(count);
        System.out.println(count2);

    }
}
