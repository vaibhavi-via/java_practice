import mypackage1.demopackage1;
import mypackage2.demopackage2;
public class AVCOEP10
{
    public static void main(String args[])
    {
        demopackage1 obj1 = new demopackage1();
        demopackage2 obj2 = new demopackage2();
        obj1.get1();
        obj2.get2();
    }
}


// C:\>cd C:\Users\vaibhavi\OneDrive\Desktop\java

// C:\Users\vaibhavi\OneDrive\Desktop\java>javac demopackage1.java

// C:\Users\vaibhavi\OneDrive\Desktop\java>javac -d . demopackage1.java

// C:\Users\vaibhavi\OneDrive\Desktop\java>javac demopackage2.java

// C:\Users\vaibhavi\OneDrive\Desktop\java>javac -d . demopackage2.java

// C:\Users\vaibhavi\OneDrive\Desktop\java>javac AVCOEP10.java

// C:\Users\vaibhavi\OneDrive\Desktop\java>java AVCOEP10