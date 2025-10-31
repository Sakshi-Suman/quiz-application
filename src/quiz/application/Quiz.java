package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Quiz extends JFrame implements ActionListener {
    
    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String useranswers[][] = new String[10][1];
    JLabel qno, question;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup groupoptions;
    JButton next, submit, lifeline;
    
    public static int timer = 15;
    public static int ans_given = 0;
    public static int count = 0;
    public static int score = 0;
    
    String name;
    String topic;
    
    Quiz(String name, String topic) {
        this.topic = topic;
        this.name = name;

        setBounds(50, 0, 1440, 850);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/quiz.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1440, 392);
        add(image);
        
        qno = new JLabel();
        qno.setBounds(100, 450, 50, 30);
        qno.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(qno);
        
        question = new JLabel();
        question.setBounds(150, 450, 900, 30);
        question.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(question);
        
        if(topic.equalsIgnoreCase("java")) {
            questions[0][0] = "Which is used to find and fix bugs in the Java programs.?";
            questions[0][1] = "JVM";
            questions[0][2] = "JDB";
            questions[0][3] = "JDK";
            questions[0][4] = "JRE";

            questions[1][0] = "What is the return type of the hashCode() method in the Object class?";
            questions[1][1] = "int";
            questions[1][2] = "Object";
            questions[1][3] = "long";
            questions[1][4] = "void";

            questions[2][0] = "Which package contains the Random class?";
            questions[2][1] = "java.util package";
            questions[2][2] = "java.lang package";
            questions[2][3] = "java.awt package";
            questions[2][4] = "java.io package";

            questions[3][0] = "An interface with no fields or methods is known as?";
            questions[3][1] = "Runnable Interface";
            questions[3][2] = "Abstract Interface";
            questions[3][3] = "Marker Interface";
            questions[3][4] = "CharSequence Interface";

            questions[4][0] = "In which memory a String is stored, when we create a string using new operator?";
            questions[4][1] = "Stack";
            questions[4][2] = "String memory";
            questions[4][3] = "Random storage space";
            questions[4][4] = "Heap memory";

            questions[5][0] = "Which of the following is a marker interface?";
            questions[5][1] = "Runnable interface";
            questions[5][2] = "Remote interface";
            questions[5][3] = "Readable interface";
            questions[5][4] = "Result interface";

            questions[6][0] = "Which keyword is used for accessing the features of a package?";
            questions[6][1] = "import";
            questions[6][2] = "package";
            questions[6][3] = "extends";
            questions[6][4] = "export";

            questions[7][0] = "In java, jar stands for?";
            questions[7][1] = "Java Archive Runner";
            questions[7][2] = "Java Archive";
            questions[7][3] = "Java Application Resource";
            questions[7][4] = "Java Application Runner";

            questions[8][0] = "Which of the following is a mutable class in java?";
            questions[8][1] = "java.lang.StringBuilder";
            questions[8][2] = "java.lang.Short";
            questions[8][3] = "java.lang.Byte";
            questions[8][4] = "java.lang.String";

            questions[9][0] = "Which of the following option leads to the portability and security of Java?";
            questions[9][1] = "Bytecode is executed by JVM";
            questions[9][2] = "The applet makes the Java code secure and portable";
            questions[9][3] = "Use of exception handling";
            questions[9][4] = "Dynamic binding between objects";
            
            answers[0][1] = "JDB";
            answers[1][1] = "int";
            answers[2][1] = "java.util package";
            answers[3][1] = "Marker Interface";
            answers[4][1] = "Heap memory";
            answers[5][1] = "Remote interface";
            answers[6][1] = "import";
            answers[7][1] = "Java Archive";
            answers[8][1] = "java.lang.StringBuilder";
            answers[9][1] = "Bytecode is executed by JVM";

        } else if(topic.equalsIgnoreCase("c")) {
            questions[0][0] = "Which of the following is NOT a valid keyword in C?";
            questions[0][1] = "static";
            questions[0][2] = "while";
            questions[0][3] = "main";
            questions[0][4] = "const";

            questions[1][0] = "What is the correct way to terminate a string in C?";
            questions[1][1] = "\\n";
            questions[1][2] = ".";
            questions[1][3] = "\\0";
            questions[1][4] = "\\t";

            questions[2][0] = "What does the & operator return when applied to a variable (e.g., &x)?";
            questions[2][1] = "The memory address of the variable";
            questions[2][2] = "The value of the variable";
            questions[2][3] = "The size of the variable";
            questions[2][4] = "A bitwise copy";

            questions[3][0] = "Which loop is guaranteed to execute at least one time?";
            questions[3][1] = "for";
            questions[3][2] = "while";
            questions[3][3] = "do...while";
            questions[3][4] = "if";

            questions[4][0] = "What is the output of the following code snippet? printf(\"%d\", 10 / 4);";
            questions[4][1] = "2.5";
            questions[4][2] = "3";
            questions[4][3] = "0";
            questions[4][4] = "2";

            questions[5][0] = "Which operator is used to access the value stored at a memory address held by a pointer?";
            questions[5][1] = "& (Address-of)";
            questions[5][2] = "* (Dereference)";
            questions[5][3] = "-> (Arrow)";
            questions[5][4] = ". (Dot)";

            questions[6][0] = "Which directive is used to include a header file in C?";
            questions[6][1] = "#include";
            questions[6][2] = "#define";
            questions[6][3] = "#ifdef";
            questions[6][4] = "#import";

            questions[7][0] = "How are arrays passed to functions in C?";
            questions[7][1] = "By value (a full copy is made)";
            questions[7][2] = "By reference (a pointer to the first element is passed)";
            questions[7][3] = "As a struct";
            questions[7][4] = "Arrays cannot be passed to functions";

            questions[8][0] = "Which keyword is used to define a new data type by grouping variables?";
            questions[8][1] = "struct";
            questions[8][2] = "union";
            questions[8][3] = "type";
            questions[8][4] = "group";

            questions[9][0] = "What is the purpose of the break statement in C?";
            questions[9][1] = "To end the program";
            questions[9][2] = "To skip the current iteration of a loop";
            questions[9][3] = "To return a value from a function";
            questions[9][4] = "To exit the current loop or switch statement";
            
            answers[0][1] = "main";
            answers[1][1] = "\0";
            answers[2][1] = "The memory address of the variable";
            answers[3][1] = "do...while";
            answers[4][1] = "2";
            answers[5][1] = "* (Dereference)";
            answers[6][1] = "#include";
            answers[7][1] = "By reference (a pointer to the first element is passed)";
            answers[8][1] = "struct";
            answers[9][1] = "To exit the current loop or switch statement";

        } else if(topic.equalsIgnoreCase("python")) {
            questions[0][0] = "Which of the following is a Python keyword?";
            questions[0][1] = "function";
            questions[0][2] = "def";
            questions[0][3] = "var";
            questions[0][4] = "array";

            questions[1][0] = "What is the data type of x = 5?";
            questions[1][1] = "str";
            questions[1][2] = "float";
            questions[1][3] = "int";
            questions[1][4] = "list";

            questions[2][0] = "Which operator is used for exponentiation (power)?";
            questions[2][1] = "^";
            questions[2][2] = "*";
            questions[2][3] = "//";
            questions[2][4] = "**";

            questions[3][0] = "How do you create a single-line comment in Python?";
            questions[3][1] = "// This is a comment";
            questions[3][2] = "/* This is a comment */";
            questions[3][3] = "# This is a comment";
            questions[3][4] = "``";

            questions[4][0] = "What is the correct way to define an empty list?";
            questions[4][1] = "list = []";
            questions[4][2] = "list = {}";
            questions[4][3] = "list = ()";
            questions[4][4] = "list = None";

            questions[5][0] = "Which function returns the number of items in a list?";
            questions[5][1] = "count()";
            questions[5][2] = "size()";
            questions[5][3] = "len()";
            questions[5][4] = "num()";

            questions[6][0] = "What will print(bool(0)) output?";
            questions[6][1] = "False";
            questions[6][2] = "True";
            questions[6][3] = "0";
            questions[6][4] = "Error";

            questions[7][0] = "How do you get the first element from a list named my_list?";
            questions[7][1] = "my_list[1]";
            questions[7][2] = "my_list[0]";
            questions[7][3] = "my_list.first()";
            questions[7][4] = "my_list.get(1)";

            questions[8][0] = "Which of these is not a valid way to define a string?";
            questions[8][1] = "\"Hello\"";
            questions[8][2] = "'Hello'";
            questions[8][3] = "\"\"\"Hello\"\"\"";
            questions[8][4] = "(Hello)";

            questions[9][0] = "What operator is used for assignment in Python?";
            questions[9][1] = "=";
            questions[9][2] = "==";
            questions[9][3] = ":=";
            questions[9][4] = "<-";
            
            answers[0][1] = "def";
            answers[1][1] = "int";
            answers[2][1] = "**";
            answers[3][1] = "# This is a comment";
            answers[4][1] = "list = []";
            answers[5][1] = "len()";
            answers[6][1] = "False";
            answers[7][1] = "my_list[0]";
            answers[8][1] = "(Hello)";
            answers[9][1] = "=";

        } else if(topic.equalsIgnoreCase("javascript")) {
            questions[0][0] = "Which keyword is used to declare a variable that cannot be reassigned?";
            questions[0][1] = "var";
            questions[0][2] = "const";
            questions[0][3] = "let";
            questions[0][4] = "static";

            questions[1][0] = "What is the result of typeof null?";
            questions[1][1] = "\"null\"";
            questions[1][2] = "\"undefined\"";
            questions[1][3] = "\"object\"";
            questions[1][4] = "\"boolean\"";

            questions[2][0] = "Which operator checks for strict equality (both value and type)?";
            questions[2][1] = "==";
            questions[2][2] = "=";
            questions[2][3] = "!=";
            questions[2][4] = "===";

            questions[3][0] = "Given let arr = [\"apple\", \"banana\", \"cherry\"];, what is arr[1]?";
            questions[3][1] = "\"apple\"";
            questions[3][2] = "\"cherry\"";
            questions[3][3] = "\"banana\"";
            questions[3][4] = "undefined";

            questions[4][0] = "How do you correctly access the name property of an object called person?";
            questions[4][1] = "person.name";
            questions[4][2] = "person(name)";
            questions[4][3] = "person->name";
            questions[4][4] = "person[name]";

            questions[5][0] = "What is the value of a variable that is declared but not initialized?";
            questions[5][1] = "null";
            questions[5][2] = "undefined";
            questions[5][3] = "0";
            questions[5][4] = "\"\" (empty string)";

            questions[6][0] = "Which method is used to select an HTML element by its ID?";
            questions[6][1] = "getElement(id)";
            questions[6][2] = "querySelector(id)";
            questions[6][3] = "findAll(id)";
            questions[6][4] = "getElementById(id)";

            questions[7][0] = "What will console.log(5 + \"5\"); output?";
            questions[7][1] = "10";
            questions[7][2] = "55";
            questions[7][3] = "\"55\"";
            questions[7][4] = "NaN";

            questions[8][0] = "Which of these is the correct syntax for an arrow function?";
            questions[8][1] = "() => {}";
            questions[8][2] = "function => {}";
            questions[8][3] = "=> function() {}";
            questions[8][4] = "arrow {}";

            questions[9][0] = "Which method adds one or more elements to the end of an array?";
            questions[9][1] = "array.pop()";
            questions[9][2] = "array.shift()";
            questions[9][3] = "array.join()";
            questions[9][4] = "array.push()";
            
            answers[0][1] = "const";
            answers[1][1] = "\"object\"";
            answers[2][1] = "===";
            answers[3][1] = "\"banana\"";
            answers[4][1] = "person.name";
            answers[5][1] = "undefined";
            answers[6][1] = "getElementById(id)";
            answers[7][1] = "\"55\"";
            answers[8][1] = "() => {}";
            answers[9][1] = "array.push()";

        } else if(topic.equalsIgnoreCase("go")) {
            questions[0][0] = "What is the keyword used to declare a variable that is initialized by the compiler?";
            questions[0][1] = "var";
            questions[0][2] = ":=";
            questions[0][3] = "let";
            questions[0][4] = "int";

            questions[1][0] = "Which package must every executable Go program contain?";
            questions[1][1] = "utils";
            questions[1][2] = "main";
            questions[1][3] = "lib";
            questions[1][4] = "system";

            questions[2][0] = "What is the only looping construct available in Go?";
            questions[2][1] = "while";
            questions[2][2] = "do-while";
            questions[2][3] = "loop";
            questions[2][4] = "for";

            questions[3][0] = "How do you start a new lightweight thread (goroutine)?";
            questions[3][1] = "thread.start(myFunc)";
            questions[3][2] = "new goroutine(myFunc)";
            questions[3][3] = "go myFunc()";
            questions[3][4] = "start myFunc()";

            questions[4][0] = "How do you make a variable or function \"exported\" (public) for other packages to use?";
            questions[4][1] = "Capitalize the first letter of its name";
            questions[4][2] = "Use the export keyword";
            questions[4][3] = "Use the public keyword";
            questions[4][4] = "Put it in a public.go file";

            questions[5][0] = "Which operator is used to get the memory address of a variable?";
            questions[5][1] = "-> (arrow)";
            questions[5][2] = "* (asterisk)";
            questions[5][3] = "& (ampersand)";
            questions[5][4] = "addr()";

            questions[6][0] = "How is error handling conventionally managed in Go functions?";
            questions[6][1] = "By returning a value of type error as the last return value";
            questions[6][2] = "Using try-catch blocks";
            questions[6][3] = "By throwing exceptions";
            questions[6][4] = "By setting a global error variable";

            questions[7][0] = "What built-in function is used to get the length of a slice or map?";
            questions[7][1] = "size()";
            questions[7][2] = "len()";
            questions[7][3] = "count()";
            questions[7][4] = "cap()";

            questions[8][0] = "What keyword is used to define a composite data type that groups fields?";
            questions[8][1] = "class";
            questions[8][2] = "type";
            questions[8][3] = "object";
            questions[8][4] = "struct";

            questions[9][0] = "How do you read a value from a channel ch?";
            questions[9][1] = "val = <-ch";
            questions[9][2] = "val = ch.read()";
            questions[9][3] = "val = ch->";
            questions[9][4] = "read(ch, val)";
            
            answers[0][1] = ":=";
            answers[1][1] = "main";
            answers[2][1] = "for";
            answers[3][1] = "go myFunc()";
            answers[4][1] = "Capitalize the first letter of its name";
            answers[5][1] = "& (ampersand)";
            answers[6][1] = "By returning a value of type error as the last return value";
            answers[7][1] = "len()";
            answers[8][1] = "struct";
            answers[9][1] = "val = <-ch";

        } else if(topic.equalsIgnoreCase("ruby")) {
            questions[0][0] = "How do you correctly embed a variable name inside a string?";
            questions[0][1] = "\"Hello, $name\"";
            questions[0][2] = "\"Hello, #{name}\"";
            questions[0][3] = "\"Hello, %name%\"";
            questions[0][4] = "'Hello, #{name}'";

            questions[1][0] = "Which symbol is used to define an instance variable in a Ruby class?";
            questions[1][1] = "$";
            questions[1][2] = "@";
            questions[1][3] = "@@";
            questions[1][4] = "&";

            questions[2][0] = "What is the key difference between a Symbol (:name) and a String (\"name\")?";
            questions[2][1] = "Symbols are mutable; Strings are immutable";
            questions[2][2] = "They are identical in every way";
            questions[2][3] = "Symbols must be all uppercase";
            questions[2][4] = "Symbols are immutable; Strings are mutable";

            questions[3][0] = "Which method is used to loop over each element in an array [1, 2, 3]?";
            questions[3][1] = ".for_each()";
            questions[3][2] = ".each {}";
            questions[3][3] = ".loop()";
            questions[3][4] = ".iterate()";

            questions[4][0] = "What keyword is used to define a method in Ruby?";
            questions[4][1] = "def";
            questions[4][2] = "function";
            questions[4][3] = "method";
            questions[4][4] = "define";

            questions[5][0] = "What will [1, 2, 3, 4].select { |n| n.even? } return?";
            questions[5][1] = "true";
            questions[5][2] = "[1, 3]";
            questions[5][3] = "[2, 4]";
            questions[5][4] = "false";

            questions[6][0] = "In Ruby, what is the boolean value of nil?";
            questions[6][1] = "false";
            questions[6][2] = "true";
            questions[6][3] = "It causes an error";
            questions[6][4] = "It has no boolean value";

            questions[7][0] = "Which conditional keyword is the opposite of if?";
            questions[7][1] = "except";
            questions[7][2] = "unless";
            questions[7][3] = "not";
            questions[7][4] = "else_if";

            questions[8][0] = "What is the name of the special method called when you create a new object with ClassName.new?";
            questions[8][1] = "initialize";
            questions[8][2] = "new";
            questions[8][3] = "constructor";
            questions[8][4] = "setup";

            questions[9][0] = "How do you add the element 5 to the end of an array arr?";
            questions[9][1] = "arr.add(5)";
            questions[9][2] = "arr.end(5)";
            questions[9][3] = "arr + 5";
            questions[9][4] = "arr.push(5)";
            
            answers[0][1] = "\"Hello, #{name}\"";
            answers[1][1] = "@";
            answers[2][1] = "Symbols are immutable; Strings are mutable";
            answers[3][1] = ".each {}";
            answers[4][1] = "def";
            answers[5][1] = "[2, 4]";
            answers[6][1] = "false";
            answers[7][1] = "unless";
            answers[8][1] = "initialize";
            answers[9][1] = "arr.push(5)";

        } else if(topic.equalsIgnoreCase("c++")) {
            questions[0][0] = "Which of the following is the correct syntax to declare a constant variable in C++?";
            questions[0][1] = "var PI = 3.14;";
            questions[0][2] = "const double PI = 3.14;";
            questions[0][3] = "constant PI = 3.14;";
            questions[0][4] = "#define PI 3.14";

            questions[1][0] = "What is the standard C++ library used for input and output operations?";
            questions[1][1] = "<stdio.h>";
            questions[1][2] = "<conio.h>";
            questions[1][3] = "<iostream>";
            questions[1][4] = "<input.h>";

            questions[2][0] = "In C++, which keyword is used to create a new object (an instance of a class)?";
            questions[2][1] = "new";
            questions[2][2] = "create";
            questions[2][3] = "alloc";
            questions[2][4] = "object";

            questions[3][0] = "How do you add a single-line comment in C++?";
            questions[3][1] = "/* This is a comment */";
            questions[3][2] = "// This is a comment";
            questions[3][3] = "``";
            questions[3][4] = "# This is a comment";

            questions[4][0] = "Which access specifier makes class members accessible only within the class itself and by friend functions?";
            questions[4][1] = "public";
            questions[4][2] = "protected";
            questions[4][3] = "internal";
            questions[4][4] = "private";

            questions[5][0] = "What does the -> operator (arrow operator) do in C++?";
            questions[5][1] = "It is used for division and assignment";
            questions[5][2] = "It refers to a member of a class using a pointer";
            questions[5][3] = "It indicates a function's return type";
            questions[5][4] = "It is a bitwise shift operator";

            questions[6][0] = "Which keyword is used to inherit properties from one class to another?";
            questions[6][1] = "public";
            questions[6][2] = "inherits";
            questions[6][3] = "extends";
            questions[6][4] = "uses";

            questions[7][0] = "What is the output of cout << (5 == 5);?";
            questions[7][1] = "true";
            questions[7][2] = "5";
            questions[7][3] = "1";
            questions[7][4] = "Error";

            questions[8][0] = "What is the primary purpose of a constructor in a C++ class?";
            questions[8][1] = "To destroy the object";
            questions[8][2] = "To define the class's methods";
            questions[8][3] = "To copy one object to another";
            questions[8][4] = "To initialize the data members of an object";

            questions[9][0] = "Which operator is used to get the memory address of a variable?";
            questions[9][1] = "* (Asterisk)";
            questions[9][2] = "-> (Arrow)";
            questions[9][3] = "$ (Dollar sign)";
            questions[9][4] = "& (Ampersand)";
            
            answers[0][1] = "const double PI = 3.14;";
            answers[1][1] = "<iostream>";
            answers[2][1] = "new";
            answers[3][1] = "// This is a comment";
            answers[4][1] = "private";
            answers[5][1] = "It refers to a member of a class using a pointer";
            answers[6][1] = "public";
            answers[7][1] = "1";
            answers[8][1] = "To initialize the data members of an object";
            answers[9][1] = "& (Ampersand)";

        } else if(topic.equalsIgnoreCase("sql")) {
            questions[0][0] = "Which SQL command is used to retrieve data from a database?";
            questions[0][1] = "GET";
            questions[0][2] = "FETCH";
            questions[0][3] = "SELECT";
            questions[0][4] = "OPEN";

            questions[1][0] = "What does the WHERE clause do?";
            questions[1][1] = "Sorts the result set";
            questions[1][2] = "Joins tables";
            questions[1][3] = "Filters records";
            questions[1][4] = "Groups records";

            questions[2][0] = "Which command is used to add new data into a database table?";
            questions[2][1] = "INSERT INTO";
            questions[2][2] = "ADD";
            questions[2][3] = "UPDATE";
            questions[2][4] = "CREATE";

            questions[3][0] = "How do you modify existing data in a table?";
            questions[3][1] = "MODIFY";
            questions[3][2] = "CHANGE";
            questions[3][3] = "UPDATE";
            questions[3][4] = "INSERT";

            questions[4][0] = "Which command is used to remove a row from a table?";
            questions[4][1] = "DELETE";
            questions[4][2] = "REMOVE";
            questions[4][3] = "DROP";
            questions[4][4] = "TRUNCATE";

            questions[5][0] = "Which keyword is used to combine rows from two or more tables?";
            questions[5][1] = "COMBINE";
            questions[5][2] = "JOIN";
            questions[5][3] = "MERGE";
            questions[5][4] = "UNION";

            questions[6][0] = "What does SELECT * mean?";
            questions[6][1] = "Select the first column";
            questions[6][2] = "Select columns with a '*' in the name";
            questions[6][3] = "Select a column named '*'";
            questions[6][4] = "Select all columns";

            questions[7][0] = "Which constraint uniquely identifies each record in a table?";
            questions[7][1] = "FOREIGN KEY";
            questions[7][2] = "UNIQUE";
            questions[7][3] = "PRIMARY KEY";
            questions[7][4] = "CHECK";

            questions[8][0] = "Which clause is used to sort the result-set in ascending or descending order?";
            questions[8][1] = "ORDER BY";
            questions[8][2] = "SORT BY";
            questions[8][3] = "GROUP BY";
            questions[8][4] = "ARRANGE";

            questions[9][0] = "What does the GROUP BY clause do?";
            questions[9][1] = "Groups rows that have the same values into summary rows";
            questions[9][2] = "Sorts the result set";
            questions[9][3] = "Combines aggregate functions";
            questions[9][4] = "Filters individual rows";
            
            answers[0][1] = "SELECT";
            answers[1][1] = "Filters records";
            answers[2][1] = "INSERT INTO";
            answers[3][1] = "UPDATE";
            answers[4][1] = "DELETE";
            answers[5][1] = "JOIN";
            answers[6][1] = "Select all columns";
            answers[7][1] = "PRIMARY KEY";
            answers[8][1] = "ORDER BY";
            answers[9][1] = "Groups rows that have the same values into summary rows";
        }
        
        opt1 = new JRadioButton();
        opt1.setBounds(170, 520, 700, 30);
        opt1.setBackground(Color.WHITE);
        opt1.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt1);
        
        opt2 = new JRadioButton();
        opt2.setBounds(170, 560, 700, 30);
        opt2.setBackground(Color.WHITE);
        opt2.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt2);
        
        opt3 = new JRadioButton();
        opt3.setBounds(170, 600, 700, 30);
        opt3.setBackground(Color.WHITE);
        opt3.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt3);
        
        opt4 = new JRadioButton();
        opt4.setBounds(170, 640, 700, 30);
        opt4.setBackground(Color.WHITE);
        opt4.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt4);
        
        groupoptions = new ButtonGroup();
        groupoptions.add(opt1);
        groupoptions.add(opt2);
        groupoptions.add(opt3);
        groupoptions.add(opt4);
        
        next = new JButton("Next");
        next.setBounds(1100, 550, 200, 40);
        next.setFont(new Font("Tahoma", Font.PLAIN, 22));
        next.setBackground(new Color(30, 144, 255));
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);
        
        lifeline = new JButton("50-50 Lifeline");
        lifeline.setBounds(1100, 630, 200, 40);
        lifeline.setFont(new Font("Tahoma", Font.PLAIN, 22));
        lifeline.setBackground(new Color(30, 144, 255));
        lifeline.setForeground(Color.WHITE);
        lifeline.addActionListener(this);
        add(lifeline);
        
        submit = new JButton("Submit");
        submit.setBounds(1100, 710, 200, 40);
        submit.setFont(new Font("Tahoma", Font.PLAIN, 22));
        submit.setBackground(new Color(30, 144, 255));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setEnabled(false);
        add(submit);
        
        start(count);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            repaint();
            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            opt4.setEnabled(true);
            
            ans_given = 1;
            if (groupoptions.getSelection() == null) {
               useranswers[count][0] = "";
            } else {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            }
            
            if (count == 8) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }
            
            count++;
            start(count);
        } else if (ae.getSource() == lifeline) {
            if (count == 2 || count == 4 || count == 6 || count == 8 || count == 9) {
                opt2.setEnabled(false);
                opt3.setEnabled(false);
            } else {
                opt1.setEnabled(false);
                opt4.setEnabled(false);
            }
            lifeline.setEnabled(false);
        } else if (ae.getSource() == submit) {
            ans_given = 1;
            if (groupoptions.getSelection() == null) {
                useranswers[count][0] = "";
            } else {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            }

            for (int i = 0; i < useranswers.length; i++) {
                if (useranswers[i][0].equals(answers[i][1])) {
                    score += 10;
                } else {
                    score += 0;
                }
            }
            setVisible(false);
            new Score(name, score);
        }
    }
    
    public void paint(Graphics g) {
        super.paint(g);
        
        String time = "Time left - " + timer + " seconds"; // 15
        g.setColor(Color.RED);
        g.setFont(new Font("Tahoma", Font.BOLD, 25));
        
        if (timer > 0) { 
            g.drawString(time, 1100, 500);
        } else {
            g.drawString("Times up!!", 1100, 500);
        }
        
        timer--; // 14
        
        try {
            Thread.sleep(1000);
            repaint();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        if (ans_given == 1) {
            ans_given = 0;
            timer = 15;
        } else if (timer < 0) {
            timer = 15;
            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            opt4.setEnabled(true);
            
            if (count == 8) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }
            if (count == 9) { // submit button
                if (groupoptions.getSelection() == null) {
                   useranswers[count][0] = "";
                } else {
                    useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                }
                
                for (int i = 0; i < useranswers.length; i++) {
                    if (useranswers[i][0].equals(answers[i][1])) {
                        score += 10;
                    } else {
                        score += 0;
                    }
                }
                setVisible(false);
                new Score(name, score);
            } else { // next button
                if (groupoptions.getSelection() == null) {
                   useranswers[count][0] = "";
                } else {
                    useranswers[count][0] = groupoptions.getSelection().getActionCommand();
                }
                count++; // 0 // 1
                start(count);
            }
        }
        
    }
    
    public void start(int count) {
        qno.setText("" + (count + 1) + ". ");
        question.setText(questions[count][0]);
        opt1.setText(questions[count][1]);
        opt1.setActionCommand(questions[count][1]);
        
        opt2.setText(questions[count][2]);
        opt2.setActionCommand(questions[count][2]);
        
        opt3.setText(questions[count][3]);
        opt3.setActionCommand(questions[count][3]);
        
        opt4.setText(questions[count][4]);
        opt4.setActionCommand(questions[count][4]);
        
        groupoptions.clearSelection();
    }
    
    public static void main(String[] args) {
        new Quiz("User", "");
    }
}
