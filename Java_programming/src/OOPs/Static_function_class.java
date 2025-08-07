package OOPs;

public class Static_function_class {
    public static class Newclass{
        String name;
        private static int num; // add private for do not change value to other class(file)

        public Newclass(String name){
            this.name=name;
            num++; // for increment value when create a new object;
        }
//        public int getnum(){ //getter non static function, it can not access by class name
//            return num;      // like System.out.println(Newclass.getnum);
//        }

        public static int getnum(){ //getter static function, it can access by class name
            return num;      // like System.out.println(Newclass.getnum);
        }

    }

}
