import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    // 1. 创建（就像 vector<String> v;）多出来的一个好用构造函数：
    //如果你手里已经有一个集合（比如 map.entrySet()），
    // 直接把它塞进 new ArrayList<>( ... ) 的括号里，
    // Java 就会一次性把里面的元素全部复制进这个新数组，不用你自己写 for 循环一个一个 add。
    List<String> list = new ArrayList<>();

   // 2. 添加元素（就像 v.push_back("a");）
   //list.add("apple");
   //list.add("banana");

    // 3. 按下标取元素（就像 v[0]，注意 Java 不能用方括号，必须用 .get()）
    String first = list.get(0); // "apple"

    // 4. 获取长度（就像 v.size()）
    int n = list.size(); // 2
}

/*二、再拆解 list.sort(...) 自定义排序
 *如果只是普通的数字或字符串排序，Java 其实很简单：
   * // 升序（默认）nums.sort(null);
 *但当我们要自定义排序规则（比如按词频从大到小，相同再按字母从小到大）时，就要传给 sort 一个“裁判规则”：
   * list.sort((a, b) -> {
    // 返回值决定 a 和 b 谁排前面
       });
       *返回值规则:Java 的 Comparator 返回的是一个 int 整数，只看正负号：
         *返回负数（比如 -1）→ a 排在 b 前面
         *返回正数（比如 1）→ b 排在 a 前面
         *返回 0 → 两人并列，顺序无所谓       */