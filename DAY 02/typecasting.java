class typecasting{
    public static void main(String[] args) {

        // 1. WIDENING CASTING
        int a = 100;
        double b = a;
        System.out.println("Int to Double: " + b);

        // 2. NARROWING CASTING
        double c = 125.6789;
        float d = (float)c;
        System.out.println("Double to Float: " + d);

        // 3. Double to Int
        double e = 45.89;
        int f = (int)e;
        System.out.println("Double to Int: " + f);

        // 4. Int to Float
        int g = 50;
        float h = g;
        System.out.println("Int to Float: " + h);

        // 5. Float to Long
        float i = 75.5f;
        long j = (long)i;
        System.out.println("Float to Long: " + j);

        // 6. Char to Int
        char k = 'A';
        int l = k;
        System.out.println("Char to Int: " + l);

        // 7. Int to Char
        int m = 66;
        char n = (char)m;
        System.out.println("Int to Char: " + n);

        // 8. String to Int
        String o = "200";
        int p = Integer.parseInt(o);
        System.out.println("String to Int: " + p);

        // 9. String to Double
        String q = "25.50";
        double r = Double.parseDouble(q);
        System.out.println("String to Double: " + r);

        // 10. String to Float
        String s = "15.5";
        float t = Float.parseFloat(s);
        System.out.println("String to Float: " + t);

        // 11. Int to String
        int u = 500;
        String v = String.valueOf(u);
        System.out.println("Int to String: " + v);

        // 12. Double to String
        double w = 99.99;
        String x = String.valueOf(w);
        System.out.println("Double to String: " + x);

        // 13. Long to Int
        long y = 1000L;
        int z = (int)y;
        System.out.println("Long to Int: " + z);
    }
}