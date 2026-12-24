import java.util.HashMap;
import java.util.Map;

/*1.java里面的hashmap与cpp当中的不同之处：
    *C++ 可以写 unordered_map<string, int>，Java 集合里只能放引用类型（包装类），必须写成 HashMap<String, Integer>。
    *get() 找不到返回 null，不会自动补 0：Java 里 map.get("java") 不存在时返回 null；如果直接写 map.get("java") + 1，运行时会直接报 NullPointerException（空指针异常）。
    *put() 是“有则覆盖，无则新增”：不管 key 原来在不在，map.put(k, v) 都会直接把 value 改成 v   */

/*
 *导入包：import Java.util.HashMap
 *创建：  HashMap<String, Integer> map = new HashMap<>();
 *一些方法：
        *map.put(key, value)：存入或覆盖键值对。
        *map.get(key)：按 key 取 value，不存在返回 null。
        *map.getOrDefault(key, 0)：计数神器。key 存在就返回原值，不存在就返回默认值 0。
        *map.containsKey(key)：判断某个 key 存不存在（返回 true / false）。
        *map.remove(key)：删除指定的 key 及其对应的值。
 *遍历 HashMap 的标准写法（entrySet()）
        *HashMap 是无序的，遍历时同时拿 key 和 value，
        最常用、效率最高的是遍历 entrySet()（需要多导一个包 import java.util.Map;）：        */


public class HashmapDemo {
    public static void main(String[] args) {
        String[] words = {"java", "cpp", "java", "python", "java", "cpp"};
        HashMap<String, Integer> map = new HashMap<>();
        for (String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);

        }
        //System.out.println(map.get("go"));
        //System.out.println(map.containsKey("go"));
        //System.out.println(map.getOrDefault("go",67));

        for(Map.Entry<String,Integer> entry:map.entrySet()){
            String s=entry.getKey();
            Integer v=entry.getValue();
            System.out.println(s+"->"+v);

        }
    }

}