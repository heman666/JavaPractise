package GenericsExamples.Example1;

import java.util.Map;

public class GenericClass2 {

    public <k,v> void methodName(k param1, v param2){
        System.out.println(param1);
        System.out.println(param2);
    }


    public <k,v> void methodName2(Map<k,v> map){
        System.out.println(map);
    }

}
