

interface button {
    public void render();
}
interface textField {
    public void render();
}
class windowsButton implements button {
    @Override
    public void render() {
        System.out.println("Windows button rendered");
    }
}
class macButton implements button {
    @Override
    public void render() {
        System.out.println("Mac button rendered");
    }
}
class windowsText implements textField {
    @Override
    public void render() {
        System.out.println("Windows text field rendered");
    }
}
class macText implements textField {
    @Override
    public void render() {
        System.out.println("Mac text field rendered");
    }
}
// abstract factory interface
interface UIFactory {
    public button createButton();
    public textField createTextField();

}
class windowsFactory implements UIFactory {
    @Override
    public button createButton() {
       return new windowsButton();
    }
    @Override
    public textField createTextField() {
       return new windowsText();
    }
}
class macFactory implements UIFactory {
    @Override
    public button createButton() {
       return new macButton();
    }
    @Override
    public textField createTextField() {
       return new macText();
    }
}
class Application {
    button b;
    textField t;
    Application(UIFactory u) {
        b = u.createButton();
        t = u.createTextField();
    }
    void render() {
        b.render();
        t.render();
    }
}
public class AbstractFactoryPattern {
    public static void main(String[] args) {
    UIFactory u1 = new windowsFactory();
    Application app1 = new Application(u1);
    app1.render();
    System.out.println("-------------------------------------");
    UIFactory u2 = new macFactory();
    Application app2 = new Application(u2);
    app2.render();
    }
}
