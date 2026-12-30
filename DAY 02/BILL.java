class BILL{
    void generate_bill(double price,int qn){
        double subtotal=price*qn;
        System.out.println("Subtotal: "+subtotal);
    }

    double generate_bill(int price,int qn){
        double subtotal=price*qn;
        return subtotal;
    }

    double generate_bill(double subtotal){
        double tax=subtotal*12/100;
        return tax;
    }
    public static void main(String[] args){
        BILL obj=new BILL();
        obj.generate_bill(100.0, 5);
        double subtotal=obj.generate_bill(100, 5);
        System.out.println("Returned subtotal :"+subtotal);

        double tax=obj.generate_bill(subtotal);
        System.out.println("GST(12%) :"+tax);

        System.out.println("Final Bill :"+(subtotal+tax));
    }

}

