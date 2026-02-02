package nestedclass;

interface Button {
    // abstract method
    void onClick();
}
//class LoginButton implements Button {
//    @Override
//    public void onClick() {
//        System.out.println("This is login button");
//    }
//}
//class CancelButton implements Button {
//    @Override
//    public void onClick() {
//        System.out.println("This is cancel button");
//    }
//}

public class AnonymousClass {

    public static void main(String[] args) {
        Button loginButton = new Button() {
            @Override
            public void onClick() {
                System.out.println("Clicked on login");
            }
        };
        loginButton.onClick();

        Button cancel = new Button() {
            @Override
            public void onClick() {
                System.out.println("Clicked on cancel");
            }
        };
        cancel.onClick();

    }
}