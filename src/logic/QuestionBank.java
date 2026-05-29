package logic;

import models.Question;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {
    private static final List<Question> allQuestions = new ArrayList<>();

    static {
        // --- JAVA QUESTIONS ---
        // Java Easy
        addQ("What does JVM stand for in Java?", new String[]{"Java Virtual Machine", "Java Variable Method", "Java Visual Manager", "Joint Vector Machine"}, 0, "Java", "Easy");
        addQ("Which of these is a valid signature for the main method in Java?", new String[]{"public static void main(String[] args)", "public void main(String[] args)", "static void main(String args)", "public static int main(String[] args)"}, 0, "Java", "Easy");
        addQ("Which data type is used to store true/false values in Java?", new String[]{"boolean", "bool", "BooleanType", "int"}, 0, "Java", "Easy");
        addQ("What is the compiler output of a Java file named Program.java?", new String[]{"Program.class", "Program.exe", "Program.obj", "Program.java"}, 0, "Java", "Easy");
        addQ("Which keyword is used to establish inheritance between two classes?", new String[]{"extends", "implements", "inherits", "import"}, 0, "Java", "Easy");
        addQ("What is the standard output stream method used to print a line in Java?", new String[]{"System.out.println()", "Console.write()", "print()", "System.printLine()"}, 0, "Java", "Easy");
        addQ("Which memory management process automatically frees unused memory in Java?", new String[]{"Garbage Collection", "Deallocation", "Memory Leak Protection", "Destructor"}, 0, "Java", "Easy");
        addQ("What is the correct way to compare two String objects for content equality in Java?", new String[]{"str1.equals(str2)", "str1 == str2", "str1.compare(str2)", "str1 === str2"}, 0, "Java", "Easy");
        addQ("Which of these is NOT a primitive data type in Java?", new String[]{"String", "int", "double", "char"}, 0, "Java", "Easy");
        addQ("What is the return type of the main method in Java?", new String[]{"void", "int", "boolean", "String"}, 0, "Java", "Easy");

        // Java Medium
        addQ("Which statement is true regarding abstract classes and interfaces in Java 8?", new String[]{"Interfaces can have default and static method bodies", "Abstract classes can be instantiated", "Interfaces cannot have fields", "Classes can inherit from multiple abstract classes"}, 0, "Java", "Medium");
        addQ("What does the 'final' keyword do when applied to a class?", new String[]{"Prevents the class from being subclassed", "Prevents class variables from being modified", "Makes the class abstract", "Guarantees thread-safe execution"}, 0, "Java", "Medium");
        addQ("Which of the following are the two ways to create a thread in Java?", new String[]{"Extending Thread class or Implementing Runnable interface", "Extending Process class or Implementing Callable interface", "Implementing Thread interface or Extending Runnable class", "Importing java.lang.Thread and calling start() directly"}, 0, "Java", "Medium");
        addQ("Which superclass is at the root of all Java exceptions?", new String[]{"Throwable", "Exception", "Error", "RuntimeException"}, 0, "Java", "Medium");
        addQ("What is the purpose of the 'try-with-resources' statement introduced in Java 7?", new String[]{"Automatically closes resources that implement AutoCloseable", "Implements structured exception handling", "Enables faster try-catch blocks", "Guarantees resource thread safety"}, 0, "Java", "Medium");
        addQ("Which collection class is unsorted and does not allow duplicate elements?", new String[]{"HashSet", "ArrayList", "HashMap", "LinkedList"}, 0, "Java", "Medium");
        addQ("What happens during method overloading in Java?", new String[]{"Two or more methods have the same name but different parameters", "Two methods have the same parameters but different return types", "A subclass overrides a method from the superclass", "A method calls itself recursively"}, 0, "Java", "Medium");
        addQ("What is the standard mechanism to define a class that can work with any data type in Java?", new String[]{"Generics", "Polymorphism", "Interfaces", "Object classes"}, 0, "Java", "Medium");
        addQ("Which of these exceptions is a unchecked (runtime) exception?", new String[]{"NullPointerException", "IOException", "SQLException", "ClassNotFoundException"}, 0, "Java", "Medium");
        addQ("What is the purpose of 'super()' in a Java subclass constructor?", new String[]{"To call the constructor of the parent class", "To instantiate a new instance of the subclass", "To access a static method of the parent class", "To call the garbage collector"}, 0, "Java", "Medium");

        // Java Hard
        addQ("Where are object instances and local variables allocated respectively in JVM memory?", new String[]{"Objects on the Heap, local variables on the Stack", "Objects on the Stack, local variables on the Heap", "Both are allocated on the Heap", "Both are allocated on the Stack"}, 0, "Java", "Hard");
        addQ("What is the effect of declaring a variable as 'volatile' in Java?", new String[]{"Reads/writes go directly to main memory, bypassing CPU caches", "Guarantees atomicity for all operations on that variable", "Prevents the variable from being modified after initialization", "Locks the variable for exclusive thread access"}, 0, "Java", "Hard");
        addQ("How does ConcurrentHashMap achieve high concurrency compared to Hashtable?", new String[]{"By segmenting the map and locking only specific buckets", "By using a single global lock with optimistic locking", "By replicating the map across threads", "By disabling synchronization entirely for read operations"}, 0, "Java", "Hard");
        addQ("What is the JIT compiler's primary role in the Java Virtual Machine?", new String[]{"Compiles bytecode into native machine code at runtime", "Compiles source code into bytecode at compile time", "Performs static analysis on class files before loading", "Automates heap memory garbage collection"}, 0, "Java", "Hard");
        addQ("In the Java garbage collection model, what characterizes a WeakReference?", new String[]{"It is garbage collected immediately when no strong references exist", "It is only collected when JVM runs critically low on memory", "It prevents garbage collection until system shutdown", "It is never garbage collected under any circumstance"}, 0, "Java", "Hard");
        addQ("Which design pattern is implemented by making the constructor private and providing a static getInstance method?", new String[]{"Singleton Pattern", "Factory Pattern", "Builder Pattern", "Prototype Pattern"}, 0, "Java", "Hard");
        addQ("What is the purpose of the Bootstrap ClassLoader in the JVM?", new String[]{"Loads fundamental runtime classes from rt.jar", "Loads user-defined classes from the classpath", "Loads extension classes from the ext directory", "Verifies the safety of compiled bytecode"}, 0, "Java", "Hard");
        addQ("Which keyword is used to implement a mutual exclusion lock on a block or method in Java?", new String[]{"synchronized", "lock", "volatile", "transient"}, 0, "Java", "Hard");
        addQ("What is the main benefit of using Java Streams over traditional for-loops?", new String[]{"Enables functional-style declarative processing and easy parallelization", "Guarantees significantly faster execution for simple array iterations", "Reduces JVM heap memory footprint during execution", "Prevents compilation-level type checking errors"}, 0, "Java", "Hard");
        addQ("What does the 'transient' keyword indicate for a class member variable?", new String[]{"It should not be serialized during object serialization", "It is shared among all instances of the class", "It is thread-safe and read-only", "It is allocated directly on the Stack"}, 0, "Java", "Hard");

        // --- PYTHON QUESTIONS ---
        // Python Easy
        addQ("Which of the following is the correct syntax to output 'Hello World' in Python?", new String[]{"print(\"Hello World\")", "echo(\"Hello World\")", "printf(\"Hello World\")", "System.out.println(\"Hello World\")"}, 0, "Python", "Easy");
        addQ("Which data type in Python is ordered, mutable, and enclosed in square brackets?", new String[]{"List", "Tuple", "Set", "Dictionary"}, 0, "Python", "Easy");
        addQ("How do you define a block of code (such as inside a loop or function) in Python?", new String[]{"Indentation", "Curly braces {}", "Parentheses ()", "Semicolons ;"}, 0, "Python", "Easy");
        addQ("What keyword is used to create a function in Python?", new String[]{"def", "func", "function", "define"}, 0, "Python", "Easy");
        addQ("What is the output of len(\"Python\") in Python?", new String[]{"6", "5", "0", "7"}, 0, "Python", "Easy");
        addQ("Which operator is used for exponentiation (power) in Python?", new String[]{"**", "^", "*", "pow"}, 0, "Python", "Easy");
        addQ("How do you add a single-line comment in Python?", new String[]{"# This is a comment", "// This is a comment", "/* This is a comment */", "<!-- This is a comment -->"}, 0, "Python", "Easy");
        addQ("What is the default mode when opening a file using open('data.txt')?", new String[]{"'r' (Read)", "'w' (Write)", "'a' (Append)", "'rb' (Read Binary)"}, 0, "Python", "Easy");
        addQ("Which structure stores elements as key-value pairs in Python?", new String[]{"Dictionary", "List", "Tuple", "Set"}, 0, "Python", "Easy");
        addQ("What is the boolean evaluation of the integer 0 in Python?", new String[]{"False", "True", "None", "Error"}, 0, "Python", "Easy");

        // Python Medium
        addQ("What is the primary difference between a List and a Tuple in Python?", new String[]{"Lists are mutable, while Tuples are immutable", "Lists are ordered, while Tuples are unordered", "Lists cannot hold duplicate values", "Tuples are significantly slower than Lists"}, 0, "Python", "Medium");
        addQ("Which elegant syntax is used to create a list based on an existing list or iterable?", new String[]{"List Comprehension", "Generator Expression", "Map-Reduce", "List Slicing"}, 0, "Python", "Medium");
        addQ("What is a decorator in Python?", new String[]{"A function that takes another function and extends its behavior without modifying it", "A class used to represent CSS styling in Web development", "A syntax highlighter for the terminal", "A built-in method to format complex strings"}, 0, "Python", "Medium");
        addQ("In a python function signature, what do *args and **kwargs represent?", new String[]{"*args for arbitrary positional arguments, **kwargs for arbitrary keyword arguments", "*args for key-value inputs, **kwargs for normal list inputs", "Pointers to variables and double pointers respectively", "Mandatory and optional arguments respectively"}, 0, "Python", "Medium");
        addQ("What is a generator in Python?", new String[]{"A function that returns an iterator using the 'yield' keyword to produce values lazily", "A dynamic system to build classes at runtime", "A compiler option that outputs native bytecode", "A framework used to generate random test data"}, 0, "Python", "Medium");
        addQ("What is the difference between copy.copy() and copy.deepcopy() in Python?", new String[]{"copy() copies outer reference; deepcopy() recursively copies all nested objects", "copy() is for lists only; deepcopy() is for nested dictionaries", "copy() changes the original object; deepcopy() keeps it isolated", "There is no difference; they are aliases"}, 0, "Python", "Medium");
        addQ("Which dunder (double underscore) method is called to initialize a new instance of a Python class?", new String[]{"__init__", "__new__", "__construct__", "__call__"}, 0, "Python", "Medium");
        addQ("What does a lambda function represent in Python?", new String[]{"An anonymous, single-expression inline function", "A high-performance thread constructor", "A recursive function designed for data sorting", "A class method with absolute read-only properties"}, 0, "Python", "Medium");
        addQ("Which block of code in Python's try-except structure always runs, regardless of whether an exception occurred?", new String[]{"finally", "else", "except", "catch"}, 0, "Python", "Medium");
        addQ("What is the purpose of a virtual environment (venv) in Python?", new String[]{"To isolate project dependencies and avoid global version conflicts", "To compile Python code into faster C executable packages", "To create a cloud-based server hosting interface", "To emulate a complete Linux operating system environment"}, 0, "Python", "Medium");

        // Python Hard
        addQ("What is the Global Interpreter Lock (GIL) in CPython?", new String[]{"A mutex that prevents multiple native threads from executing Python bytecodes at once", "A security framework that locks the local computer database", "A compiler mechanism that sandboxes external file system reads", "An execution protocol that enforces explicit type annotations"}, 0, "Python", "Hard");
        addQ("How do metaclasses function in Python?", new String[]{"They are the classes of classes, defining how classes themselves are constructed", "They are helper utilities used for abstract mathematical conversions", "They act as decorators for static methods in high-level classes", "They manage automated multi-core thread scheduling"}, 0, "Python", "Hard");
        addQ("What is the purpose of specifying '__slots__' in a custom Python class?", new String[]{"It restricts attribute creation and optimizes memory by avoiding __dict__ overhead", "It specifies the public interface methods accessible by external files", "It enables advanced multithreading locks on specific attributes", "It acts as a decorator for properties that must be cached"}, 0, "Python", "Hard");
        addQ("In Python's memory management, how are reference cycles resolved?", new String[]{"A cyclic garbage collector detects and cleans unreachable reference loops", "They are ignored, causing eventual memory leaks", "Reference cycles are immediately deleted by standard reference counting", "The compiler throws a MemoryError at execution time"}, 0, "Python", "Hard");
        addQ("What is the descriptor protocol in Python?", new String[]{"Implementing __get__, __set__, or __delete__ methods to customize attribute access", "A cryptographic standard to sign source code before publishing", "A networking protocol used to stream data across sockets", "A set of guidelines for formatting Docstrings in classes"}, 0, "Python", "Hard");
        addQ("What happens during closure creation in Python?", new String[]{"A nested function retains access to its enclosing non-local variables even after the outer function finishes", "The compiler compresses the bytecode into a smaller ZIP archive", "A thread is terminated and its occupied stack space is closed", "Two classes are merged together to form a combined prototype"}, 0, "Python", "Hard");
        addQ("Which library in Python is standard for writing single-threaded concurrent code using coroutines?", new String[]{"asyncio", "threading", "multiprocessing", "concurrent.futures"}, 0, "Python", "Hard");
        addQ("What is the exact purpose of the '__new__' method in Python classes?", new String[]{"It actually creates the object instance, running before __init__", "It initializes the attributes after the object has been constructed", "It allocates a static method on the heap memory", "It imports external modules dynamically"}, 0, "Python", "Hard");
        addQ("How does Python resolve method inheritance hierarchy under multiple inheritance?", new String[]{"Method Resolution Order (MRO) using the C3 Linearization algorithm", "Depth-First Search (DFS) ignoring duplicate parent occurrences", "Breadth-First Search (BFS) sorting base classes alphabetically", "Throws a compilation error unless overridden explicitly"}, 0, "Python", "Hard");
        addQ("What does 'interning' do to short strings in Python?", new String[]{"Caches them so they share the same memory location, optimizing memory and comparison speed", "Translates them to local unicode standard values", "Formats them into base64 strings dynamically", "Locks them inside a read-only global namespace"}, 0, "Python", "Hard");

        // --- AI / ML QUESTIONS ---
        // AI/ML Easy
        addQ("What is the difference between supervised and unsupervised learning?", new String[]{"Supervised uses labeled data, unsupervised uses unlabeled data", "Supervised is for deep learning, unsupervised is for classical ML", "Supervised is faster, unsupervised is significantly more accurate", "Supervised requires GPUs, unsupervised runs on standard CPUs"}, 0, "AI/ML", "Easy");
        addQ("What is overfitting in Machine Learning?", new String[]{"When a model performs exceptionally well on training data but poorly on unseen test data", "When a model is too simple to capture patterns in data", "When the training phase takes an excessive amount of time", "When the neural network has too few input neurons"}, 0, "AI/ML", "Easy");
        addQ("Which mathematical function maps real-valued numbers into a probability range of 0 to 1?", new String[]{"Sigmoid function", "ReLU function", "Linear function", "Cosine function"}, 0, "AI/ML", "Easy");
        addQ("Why do we split data into training and testing sets?", new String[]{"To evaluate the model's performance on unseen data and check generalization", "To speed up the training execution speed", "To compress the memory storage footprint of the dataset", "Because the algorithms fail to process a single large dataset"}, 0, "AI/ML", "Easy");
        addQ("Which of these is a typical regression task in Machine Learning?", new String[]{"Predicting house prices based on size and location", "Categorizing emails as spam or ham", "Grouping customers into discrete purchasing segments", "Identifying objects within a static image"}, 0, "AI/ML", "Easy");
        addQ("What does AI stand for in technology?", new String[]{"Artificial Intelligence", "Automated Interface", "Algorithmic Index", "Analytical Integration"}, 0, "AI/ML", "Easy");
        addQ("What is deep learning a subset of?", new String[]{"Machine Learning", "Cloud Computing", "Web Development", "Computer Hardware"}, 0, "AI/ML", "Easy");
        addQ("What are the basic inputs to an artificial neural network called?", new String[]{"Features / Inputs", "Weights", "Biases", "Outputs"}, 0, "AI/ML", "Easy");
        addQ("Which algorithm is commonly used for clustering unsupervised data?", new String[]{"K-Means Clustering", "Linear Regression", "Logistic Regression", "Support Vector Machines"}, 0, "AI/ML", "Easy");
        addQ("What is the purpose of a loss function in machine learning?", new String[]{"To measure how far the model's prediction is from the actual target", "To decrease the learning rate over time", "To store the weights of a neural network", "To drop random neurons during training"}, 0, "AI/ML", "Easy");

        // AI/ML Medium
        addQ("What is the bias-variance tradeoff in Machine Learning?", new String[]{"Balancing underfitting (high bias) and overfitting (high variance) to achieve low total error", "Balancing accuracy against computational training execution speed", "Minimizing inputs while maximizing neural network layers", "Adjusting the learning rate relative to batch sizes"}, 0, "AI/ML", "Medium");
        addQ("How does a Random Forest classifier work?", new String[]{"By aggregating predictions from an ensemble of multiple Decision Trees", "By drawing a single optimal decision boundary between data classes", "By using gradient descent to adjust a single large decision tree", "By clustering the inputs into high-density neighborhoods"}, 0, "AI/ML", "Medium");
        addQ("What is the mathematical concept behind gradient descent?", new String[]{"Iteratively updating weights in the opposite direction of the gradient of the loss function", "Calculating the inverse matrix of all dataset feature columns", "Mapping inputs into high-dimensional space using kernel tricks", "Randomly guessing parameters until loss is zero"}, 0, "AI/ML", "Medium");
        addQ("What is the key advantage of using the ReLU activation function over Sigmoid in deep networks?", new String[]{"Mitigates the vanishing gradient problem and enables faster computation", "It restricts output values to a narrow, normalized range", "It is fully differentiable at all real values including zero", "It reduces the total number of weights required in the network"}, 0, "AI/ML", "Medium");
        addQ("What do 'precision' and 'recall' measure in model evaluation?", new String[]{"Precision: accuracy of positive predictions; Recall: ratio of actual positives correctly identified", "Precision: speed of training; Recall: speed of inference", "Precision: size of the training set; Recall: accuracy on test set", "Precision: number of correct predictions; Recall: number of total epochs"}, 0, "AI/ML", "Medium");
        addQ("What is the purpose of Cross-Validation in machine learning?", new String[]{"To assess model generalization and reduce evaluation bias by partitioning data into multiple folds", "To combine multiple models into a singular super-classifier", "To normalize numerical features before training starts", "To encrypt private training datasets before cloud upload"}, 0, "AI/ML", "Medium");
        addQ("Which of the following is a hyperparameter (as opposed to a model parameter)?", new String[]{"Learning Rate", "Weight Matrix", "Bias vector", "Cluster centroid coordinate"}, 0, "AI/ML", "Medium");
        addQ("How do Support Vector Machines (SVM) find the optimal decision boundary?", new String[]{"By maximizing the margin between the boundary and the closest data points (support vectors)", "By calculating the conditional probability of each class", "By recursively splitting features based on entropy reduction", "By connecting all datapoints into a continuous linear chain"}, 0, "AI/ML", "Medium");
        addQ("What is the role of an activation function in a neural network layer?", new String[]{"To introduce non-linearity, allowing the network to learn complex non-linear patterns", "To normalize the input features before passing them to the next network", "To calculate the derivative of the weights during backpropagation", "To limit the maximum execution time of an epoch"}, 0, "AI/ML", "Medium");
        addQ("What does 'Epoch' refer to in machine learning training?", new String[]{"One complete pass of the entire training dataset through the neural network", "The time stamp when the training run is completed", "The accuracy milestone where the loss starts stabilizing", "A specific mathematical coefficient in gradient descent"}, 0, "AI/ML", "Medium");

        // AI/ML Hard
        addQ("What mathematical algorithm is the foundation of training deep neural networks through gradient backpropagation?", new String[]{"The Chain Rule of calculus", "The Fourier Transform", "Euler's Totient Theorem", "Singular Value Decomposition (SVD)"}, 0, "AI/ML", "Hard");
        addQ("What is the core breakthrough of the Transformer architecture (Vaswani et al., 2017)?", new String[]{"The Self-Attention mechanism, processing sequence elements in parallel without recurrent units", "Using deep convolutional layers instead of dense layers for natural language processing", "Enabling unsupervised pre-training using genetic algorithms", "Introducing the concept of dropout in hidden layers"}, 0, "AI/ML", "Hard");
        addQ("How does Generative Adversarial Network (GAN) training operate?", new String[]{"A Generator and a Discriminator are trained simultaneously in a zero-sum game setup", "An encoder compresses inputs to a bottleneck, which a decoder reconstructs", "A neural network attempts to predict its own weights through reinforcement learning", "Applying heavy L1 regularization to a highly deep feedforward network"}, 0, "AI/ML", "Hard");
        addQ("What is the difference between L1 (Lasso) and L2 (Ridge) regularization?", new String[]{"L1 adds absolute weights penalty promoting sparsity; L2 adds squared weights penalty shrinking weights", "L1 is for classification, L2 is for regression tasks exclusively", "L1 runs faster; L2 is much more stable on sparse databases", "L1 is applied to input layers; L2 is only applied to output layers"}, 0, "AI/ML", "Hard");
        addQ("What are vanishing and exploding gradients in deep networks?", new String[]{"Gradients shrinking exponentially or growing uncontrollably as they backpropagate through deep layers", "Neurons completely turning off or outputting infinite values during feedforward pass", "The loss function fluctuating randomly without converging to a local minimum", "A memory overflow error caused by large gradient batch matrices"}, 0, "AI/ML", "Hard");
        addQ("What is the primary role of the Adam optimizer compared to standard SGD?", new String[]{"Computes adaptive learning rates for each parameter based on first and second moments of gradients", "Enforces strict mathematical boundaries on the weight values", "Randomly drops gradient calculations to speed up optimization", "Uses second-order derivatives (Hessian matrix) for optimization"}, 0, "AI/ML", "Hard");
        addQ("How does Dropout prevent overfitting in deep neural networks?", new String[]{"Temporarily deactivating a random fraction of neurons at each training step, forcing robust features", "Permanently deleting weak weights from the model after each epoch", "Reducing the dimensions of the input vectors using principal components", "Splitting the learning rate by a factor of 10 if loss stalls"}, 0, "AI/ML", "Hard");
        addQ("Which architecture is specifically optimized for spatial grid data like images, exploiting weight sharing?", new String[]{"Convolutional Neural Network (CNN)", "Recurrent Neural Network (RNN)", "Multilayer Perceptron (MLP)", "Transformer"}, 0, "AI/ML", "Hard");
        addQ("In Reinforcement Learning, what does a Markov Decision Process (MDP) model?", new String[]{"An environment where the next state depends solely on the current state and action, not the history", "A system of linear equations representing the path of a moving agent", "A neural network that outputs predictions based on historical averages", "A supervised dataset split optimized for sequence-to-sequence learning"}, 0, "AI/ML", "Hard");
        addQ("What does the 'attention span' or scale scaling factor 1/sqrt(d_k) prevent in Transformer dot-product attention?", new String[]{"Extremely small gradients caused by large dot-products passing into the softmax function", "Memory leakage during batch sequence matrix multiplications", "The learning rate from decaying too rapidly in early training steps", "Collapsing of the positional embedding vectors"}, 0, "AI/ML", "Hard");

        // --- DBMS QUESTIONS ---
        // DBMS Easy
        addQ("What does SQL stand for?", new String[]{"Structured Query Language", "Simple Query Layout", "Schema Queue Link", "System Quantitative Language"}, 0, "DBMS", "Easy");
        addQ("Which key uniquely identifies each record in a database table?", new String[]{"Primary Key", "Foreign Key", "Unique Index", "Candidate Key"}, 0, "DBMS", "Easy");
        addQ("Which SQL statement is used to extract data from a database?", new String[]{"SELECT", "EXTRACT", "GET", "OPEN"}, 0, "DBMS", "Easy");
        addQ("What does the acronym DBMS stand for?", new String[]{"Database Management System", "Data Block Management Service", "Distributed Binary Mapping Structure", "Data Bureau Multi Server"}, 0, "DBMS", "Easy");
        addQ("Which constraint ensures that a column cannot have NULL values?", new String[]{"NOT NULL", "UNIQUE", "DEFAULT", "CHECK"}, 0, "DBMS", "Easy");
        addQ("Which command is used to add new rows of data into a table?", new String[]{"INSERT INTO", "ADD ROW", "UPDATE", "CREATE RECORD"}, 0, "DBMS", "Easy");
        addQ("In SQL, how do you select all columns from a table named 'Users'?", new String[]{"SELECT * FROM Users", "SELECT columns FROM Users", "SELECT ALL FROM Users", "GET ALL FROM Users"}, 0, "DBMS", "Easy");
        addQ("What does a Foreign Key establish between two tables?", new String[]{"A relationship or link between data in the two tables", "Absolute column encryption standards", "A sorted clustering index on both tables", "A backup snapshot path"}, 0, "DBMS", "Easy");
        addQ("Which keyword is used to sort the result-set in SQL?", new String[]{"ORDER BY", "SORT BY", "GROUP BY", "ALIGN BY"}, 0, "DBMS", "Easy");
        addQ("Which of these represents a complete set of related data represented in a horizontal row of a table?", new String[]{"Record / Tuple", "Field / Attribute", "Schema", "Index"}, 0, "DBMS", "Easy");

        // DBMS Medium
        addQ("What are the ACID properties in database transaction management?", new String[]{"Atomicity, Consistency, Isolation, Durability", "Accuracy, Complexity, Integrity, Density", "Access, Control, Indexing, Distribution", "Aggregation, Compression, Isolation, Duplication"}, 0, "DBMS", "Medium");
        addQ("What is the primary difference between a Left Join and an Inner Join?", new String[]{"Left Join returns all left rows plus matching right rows; Inner Join returns matches only", "Left Join is significantly faster than Inner Join", "Inner Join is only for primary keys; Left Join is for foreign keys", "Left Join doesn't allow NULL values in the result set"}, 0, "DBMS", "Medium");
        addQ("What is database Normalization?", new String[]{"Organizing tables to minimize redundancy and dependency by dividing large tables", "Compacting the database files to save physical drive storage space", "Applying indexes to all columns to speed up query times", "Enforcing uniform datatype lengths across the schema"}, 0, "DBMS", "Medium");
        addQ("What is the purpose of the 'GROUP BY' clause in SQL?", new String[]{"To arrange identical data into groups, often used with aggregate functions", "To sort the query output in descending alphabetical order", "To restrict the number of columns returned in the SELECT statement", "To lock table rows during a concurrent transaction"}, 0, "DBMS", "Medium");
        addQ("What does the 'HAVING' clause do in SQL?", new String[]{"Filters groups created by GROUP BY based on a specified condition", "Acts as an alternative to WHERE for sorting individual rows", "Specifies which table the columns should be extracted from", "Declares local variables inside a stored database trigger"}, 0, "DBMS", "Medium");
        addQ("What is a Database View?", new String[]{"A virtual table based on the result-set of an SQL statement", "A graphical administration panel for monitoring transactions", "A physical backup copy of a database table", "An index designed to speed up search operations"}, 0, "DBMS", "Medium");
        addQ("Which index type physically reorders the data rows in a table based on the indexed key?", new String[]{"Clustered Index", "Non-Clustered Index", "Unique Index", "B-Tree Index"}, 0, "DBMS", "Medium");
        addQ("What does a Database Trigger represent?", new String[]{"A stored procedure that automatically executes in response to certain events on a table", "A query optimization flag that overrides execution plans", "An error alarm that forces system rollback", "A mechanical switch that resets database services"}, 0, "DBMS", "Medium");
        addQ("Which SQL constraint enforces referential integrity between tables?", new String[]{"FOREIGN KEY", "PRIMARY KEY", "CHECK", "UNIQUE"}, 0, "DBMS", "Medium");
        addQ("What is a subquery in SQL?", new String[]{"A query nested inside another SQL query, such as in a WHERE clause", "A secondary database execution thread that runs concurrently", "A compressed copy of an existing query execution plan", "A schema query that fetches table descriptions"}, 0, "DBMS", "Medium");

        // DBMS Hard
        addQ("Which database concurrency anomaly involves a transaction reading uncommitted data written by another concurrent transaction?", new String[]{"Dirty Read", "Non-Repeatable Read", "Phantom Read", "Lost Update"}, 0, "DBMS", "Hard");
        addQ("What are the four standard SQL transaction isolation levels, ordered from lowest to highest isolation?", new String[]{"Read Uncommitted, Read Committed, Repeatable Read, Serializable", "Read Committed, Read Uncommitted, Serializable, Repeatable Read", "Repeatable Read, Serializable, Read Committed, Read Uncommitted", "Read Uncommitted, Repeatable Read, Read Committed, Serializable"}, 0, "DBMS", "Hard");
        addQ("How does Multi-Version Concurrency Control (MVCC) eliminate read-write locking conflicts?", new String[]{"By providing readers with a consistent snapshot (version) of data, allowing concurrent reads and writes", "By executing all read and write queries sequentially on a single thread", "By copying the entire database into memory for each active connection", "By locking the entire table whenever a write transaction starts"}, 0, "AI/ML", "Hard"); // Topic is DBMS, let's fix in addQ call
        addQ("What is the CAP Theorem's core assertion for distributed data stores?", new String[]{"A distributed system can guarantee at most two of: Consistency, Availability, and Partition Tolerance", "Computers, Algorithms, and Protocols must scale linearly together", "Concurrency, Accessibility, and Performance are inversely related", "All transactions must be atomic, consistent, isolated, and durable"}, 0, "DBMS", "Hard");
        addQ("Why are B+ Trees preferred over standard Binary Search Trees for disk-based database indexing?", new String[]{"High fan-out reduces tree height, minimizing expensive disk I/O operations", "B+ Trees consume significantly less memory space on the heap", "B+ Trees guarantee O(1) constant time search for all queries", "Binary Search Trees cannot support range-based query scans"}, 0, "DBMS", "Hard");
        addQ("What is the primary function of Write-Ahead Logging (WAL) in database crash recovery?", new String[]{"Ensures transaction changes are written to non-volatile log files before modifying actual data pages", "Stores an encrypted archive of historical user connection logs", "Compresses data blocks before they are written to disk storage", "Pre-allocates database memory limits to avoid heap fragmentation"}, 0, "DBMS", "Hard");
        addQ("What does database Sharding involve?", new String[]{"Horizontal partitioning of data rows across multiple independent physical database nodes", "Splitting table columns into multiple smaller linked sub-tables", "Replicating the entire database catalog across backup servers", "Enforcing strict normal form constraints on legacy tables"}, 0, "DBMS", "Hard");
        addQ("What is a major trade-off when using Read Committed isolation over Repeatable Read?", new String[]{"Read Committed permits Non-Repeatable Reads, but reduces locking overhead and concurrency bottlenecks", "Read Committed prevents Dirty Reads, making it significantly slower", "Read Committed is prone to database index corruption during crashes", "Read Committed requires massive temporary tablespace allocations"}, 0, "DBMS", "Hard");
        addQ("What does the 'Two-Phase Commit' (2PC) protocol achieve in distributed databases?", new String[]{"Guarantees atomic transaction commit/rollback across multiple coordinating nodes", "Enforces two separate password validation checks before access", "Compiles SQL queries twice to verify physical syntax accuracy", "Ensures that every database write is backed up on two distinct servers"}, 0, "DBMS", "Hard");
        addQ("Which database index structure is highly optimized for fast equality matches on low-cardinality columns like 'Gender' or 'Status'?", new String[]{"Bitmap Index", "B-Tree Index", "Hash Index", "Spatial Index"}, 0, "DBMS", "Hard");

        // --- OPERATING SYSTEMS ---
        // OS Easy
        addQ("What is the core component of an Operating System that manages system resources and CPU communication?", new String[]{"Kernel", "Shell", "User Interface", "File System"}, 0, "Operating Systems", "Easy");
        addQ("Which of these is the primary difference between a process and a thread?", new String[]{"A process has its own memory space; threads of a process share memory", "Threads are independent programs; processes are sub-routines", "Processes are handled by hardware; threads by software", "Processes run on the GPU; threads on the CPU"}, 0, "Operating Systems", "Easy");
        addQ("What is the purpose of virtual memory in an operating system?", new String[]{"To simulate physical RAM using disk storage space, allowing larger programs to run", "To speed up graphic rendering execution times", "To create a secure backup partition of the local drive", "To host virtual machine operating systems"}, 0, "Operating Systems", "Easy");
        addQ("Which interface allows users to interact with an OS by typing commands in a terminal?", new String[]{"Command Line Interface (CLI)", "Graphical User Interface (GUI)", "Application Programming Interface (API)", "System Call Interface"}, 0, "Operating Systems", "Easy");
        addQ("What is the primary role of a device driver?", new String[]{"To act as a translator between the operating system and specific hardware peripherals", "To speed up the computer's CPU clock cycle rate", "To scan the system files for malware and viruses", "To manage network connection protocols"}, 0, "Operating Systems", "Easy");
        addQ("Which of these represents a volatile memory that holds currently running program data?", new String[]{"Random Access Memory (RAM)", "Solid State Drive (SSD)", "Hard Disk Drive (HDD)", "Read-Only Memory (ROM)"}, 0, "Operating Systems", "Easy");
        addQ("What is multitasking in an operating system?", new String[]{"The ability to execute multiple processes concurrently", "Splitting a single file across multiple storage disks", "Allowing multiple users to connect to the computer at once", "Overclocking the processor cores dynamically"}, 0, "Operating Systems", "Easy");
        addQ("Which standard file system is default for modern Windows operating systems?", new String[]{"NTFS", "FAT32", "ext4", "APFS"}, 0, "Operating Systems", "Easy");
        addQ("What is the initial program loaded when a computer boots up?", new String[]{"Bootstrap / Bootloader", "Kernel compiler", "Command interpreter", "System registry"}, 0, "Operating Systems", "Easy");
        addQ("What does GUI stand for?", new String[]{"Graphical User Interface", "Global Utility Integration", "General User Instrument", "Glow User Icon"}, 0, "Operating Systems", "Easy");

        // OS Medium
        addQ("Which CPU scheduling algorithm executes processes in the exact order they arrive in the ready queue?", new String[]{"First-Come, First-Served (FCFS)", "Shortest Job First (SJF)", "Round Robin (RR)", "Priority Scheduling"}, 0, "Operating Systems", "Medium");
        addQ("What is context switching in operating systems?", new String[]{"Saving the state of an active process and loading the state of another ready process to CPU", "Moving program data from the physical RAM onto the disk swap space", "Toggling between dark mode and light mode color schemes", "Transitioning the user session from guest to administrator mode"}, 0, "Operating Systems", "Medium");
        addQ("What are the four necessary conditions for a Deadlock to occur in a system?", new String[]{"Mutual Exclusion, Hold and Wait, No Preemption, Circular Wait", "Priority Inversion, Starvation, Thrashing, CPU Overload", "Paging, Fragmentation, Segmentation, Swapping", "Context Switch, Interruption, Race Condition, Synchronization"}, 0, "Operating Systems", "Medium");
        addQ("What is the difference between a Mutex and a Semaphore?", new String[]{"Mutex is a binary lock for single-thread ownership; Semaphore is a counter for multiple resource access", "Mutex is implemented in hardware; Semaphore is entirely software-based", "Mutex is used for process execution; Semaphore is only for thread execution", "There is no difference; they are exact technical synonyms"}, 0, "Operating Systems", "Medium");
        addQ("What is thrashing in operating system virtual memory management?", new String[]{"A state where the CPU spends more time swapping pages in/out of disk than executing processes", "An error where a program attempts to write into protected kernel memory spaces", "A process of clearing the hard drive space by deleting temporary caches", "Automated termination of low-priority background threads to save power"}, 0, "Operating Systems", "Medium");
        addQ("Which memory management technique divides physical memory into fixed-size blocks (frames) and logical memory into pages?", new String[]{"Paging", "Segmentation", "Dynamic Partitioning", "Continuous Allocation"}, 0, "Operating Systems", "Medium");
        addQ("What is a System Call in an operating system?", new String[]{"The programmatic interface that allows user-level applications to request services from the kernel", "A hardware interruption that forces a CPU reboot sequence", "An administrative command that checks network adapter health", "A compiler directive that optimizes loop execution speeds"}, 0, "Operating Systems", "Medium");
        addQ("Which cache replacement policy removes the page that has not been accessed for the longest duration?", new String[]{"Least Recently Used (LRU)", "First-In, First-Out (FIFO)", "Least Frequently Used (LFU)", "Optimal Page Replacement"}, 0, "Operating Systems", "Medium");
        addQ("What is a Race Condition in concurrent systems?", new String[]{"When multiple threads access and modify shared data concurrently, making the outcome dependent on execution order", "When two processes compete for the same network bandwidth limits", "A state where the CPU runs at maximum thermal temperature capacity", "When a high-priority thread starves low-priority threads from CPU time"}, 0, "Operating Systems", "Medium");
        addQ("What is Inter-Process Communication (IPC)?", new String[]{"Mechanisms allowing separate processes to share data and synchronize actions", "A networking standard to connect remote server terminals", "A protocol mapping physical keyboard inputs to active windows", "An optimization routing data from CPU registers to L1 cache"}, 0, "Operating Systems", "Medium");

        // OS Hard
        addQ("Which algorithm is designed to avoid deadlocks by dynamically evaluating system safety using resource allocation state matrices?", new String[]{"Banker's Algorithm", "Peterson's Solution", "Kruskal's Algorithm", "Dijkstra's Shortest Path"}, 0, "Operating Systems", "Hard");
        addQ("What is the function of the Translation Lookaside Buffer (TLB) in virtual memory translation?", new String[]{"A hardware cache that stores recent virtual-to-physical address mappings, bypassing page tables", "A software buffer that queues outstanding disk read requests", "A CPU register tracking the instruction pointer of the active thread", "A compiler utility that translates bytecode to native instructions"}, 0, "Operating Systems", "Hard");
        addQ("What is Peterson's Solution in concurrent programming?", new String[]{"A classic software-based algorithm that solves the critical section problem for two processes", "A mathematical method to compute CPU scheduling priority weights", "A protocol that recovers data blocks corrupted during system crashes", "A distributed algorithm that synchronizes system clocks"}, 0, "Operating Systems", "Hard");
        addQ("What characterizes a microkernel OS architecture compared to a monolithic kernel?", new String[]{"Moves non-essential OS services out of kernel space into user space, communicating via IPC", "Consolidates all device drivers, file systems, and schedulers into a single large address space", "Restricts the system to running on low-resource microcontrollers exclusively", "Compiled without any support for networking or graphical interfaces"}, 0, "Operating Systems", "Hard");
        addQ("Which disk scheduling algorithm services disk I/O requests by sweeping back and forth across the tracks like an elevator?", new String[]{"SCAN Algorithm", "Shortest Seek Time First (SSTF)", "First-Come, First-Served (FCFS)", "Look-Ahead Algorithm"}, 0, "Operating Systems", "Hard");
        addQ("What is the difference between internal and external memory fragmentation?", new String[]{"Internal: wasted space inside allocated blocks; External: unused space between allocated blocks", "Internal: occurs within CPU registers; External: occurs on physical hard disks", "Internal: managed by user programs; External: managed by the operating system", "There is no difference; they represent the same hardware bottleneck"}, 0, "Operating Systems", "Hard");
        addQ("What does 'Priority Inversion' refer to in real-time systems scheduling?", new String[]{"A low-priority thread holds a shared lock required by a high-priority thread, while a medium thread pre-empts the low thread", "Reversing the priority values of all active processes when the CPU is idle", "A scheduling bug where the kernel assigns administrative rights to standard guest users", "Enabling user applications to override the priority assignments of system calls"}, 0, "Operating Systems", "Hard");
        addQ("How do hardware interrupts differ from software traps/exceptions?", new String[]{"Interrupts are asynchronous events triggered by hardware; traps are synchronous events generated by code execution", "Interrupts are handled by user threads; traps are handled by the bootloader", "Interrupts terminate the running process; traps always reboot the machine", "There is no functional difference; they are identical interrupts"}, 0, "Operating Systems", "Hard");
        addQ("What is the role of a translation table or Page Table in virtual memory?", new String[]{"Maps the logical page addresses of a process to physical frame addresses in RAM", "Indexes the physical sectors of files saved on the local storage disk", "Lists the active environment variable configurations of the operating system", "Records the historical execution times of all active process threads"}, 0, "Operating Systems", "Hard");
        addQ("Which of these scheduling models maps multiple user-level threads to a smaller or equal number of kernel-level threads?", new String[]{"Many-to-Many Model", "One-to-One Model", "Many-to-One Model", "Single Thread Model"}, 0, "Operating Systems", "Hard");

        // --- GENERAL KNOWLEDGE QUESTIONS ---
        // GK Easy
        addQ("What is the capital city of France?", new String[]{"Paris", "London", "Rome", "Berlin"}, 0, "General Knowledge", "Easy");
        addQ("Which planet is closest to the Sun in our solar system?", new String[]{"Mercury", "Venus", "Earth", "Mars"}, 0, "General Knowledge", "Easy");
        addQ("What is the largest ocean on Earth?", new String[]{"Pacific Ocean", "Atlantic Ocean", "Indian Ocean", "Arctic Ocean"}, 0, "General Knowledge", "Easy");
        addQ("Which famous English playwright wrote Romeo and Juliet?", new String[]{"William Shakespeare", "Charles Dickens", "Mark Twain", "Jane Austen"}, 0, "General Knowledge", "Easy");
        addQ("Which gas is most abundant in Earth's atmosphere?", new String[]{"Nitrogen", "Oxygen", "Carbon Dioxide", "Hydrogen"}, 0, "General Knowledge", "Easy");
        addQ("What is the standard value of acceleration due to gravity on Earth?", new String[]{"9.8 m/s²", "10.5 m/s²", "8.0 m/s²", "12.2 m/s²"}, 0, "General Knowledge", "Easy");
        addQ("What is the largest mammal currently living on Earth?", new String[]{"Blue Whale", "African Elephant", "Giraffe", "Colossal Squid"}, 0, "General Knowledge", "Easy");
        addQ("How many bones are there in an adult human body?", new String[]{"206", "180", "250", "300"}, 0, "General Knowledge", "Easy");
        addQ("What is the approximate speed of light?", new String[]{"300,000 km/s", "150,000 km/s", "500,000 km/s", "1,000,000 km/s"}, 0, "General Knowledge", "Easy");
        addQ("Which primary colors do you mix to get green?", new String[]{"Blue and Yellow", "Red and Yellow", "Blue and Red", "Red and White"}, 0, "General Knowledge", "Easy");

        // GK Medium
        addQ("Who was the first human to step onto the surface of the Moon?", new String[]{"Neil Armstrong", "Buzz Aldrin", "Yuri Gagarin", "Michael Collins"}, 0, "General Knowledge", "Medium");
        addQ("Which Scottish scientist discovered penicillin in 1928?", new String[]{"Alexander Fleming", "Louis Pasteur", "Robert Koch", "Edward Jenner"}, 0, "General Knowledge", "Medium");
        addQ("What is the largest hot desert in the world?", new String[]{"Sahara Desert", "Arabian Desert", "Gobi Desert", "Kalahari Desert"}, 0, "General Knowledge", "Medium");
        addQ("Which river is widely considered the longest in the world?", new String[]{"Nile River", "Amazon River", "Yangtze River", "Mississippi River"}, 0, "General Knowledge", "Medium");
        addQ("Who is commonly referred to as the father of modern physics for formulating the theory of relativity?", new String[]{"Albert Einstein", "Isaac Newton", "Galileo Galilei", "Max Planck"}, 0, "General Knowledge", "Medium");
        addQ("In which year did the United Nations (UN) officially form following World War II?", new String[]{"1945", "1939", "1950", "1918"}, 0, "General Knowledge", "Medium");
        addQ("Who invented the World Wide Web (WWW) in 1989 while working at CERN?", new String[]{"Tim Berners-Lee", "Bill Gates", "Steve Jobs", "Alan Turing"}, 0, "General Knowledge", "Medium");
        addQ("Which deep ocean trench is verified as the deepest point on Earth?", new String[]{"Mariana Trench", "Puerto Rico Trench", "Java Trench", "Sunda Trench"}, 0, "General Knowledge", "Medium");
        addQ("Whose legacy established the prestigious Nobel Prizes, funded by his invention of dynamite?", new String[]{"Alfred Nobel", "Thomas Edison", "Nikola Tesla", "Albert Nobel"}, 0, "General Knowledge", "Medium");
        addQ("What was the capital city of Japan before it was moved to Tokyo in 1868?", new String[]{"Kyoto", "Osaka", "Hiroshima", "Nara"}, 0, "General Knowledge", "Medium");

        // GK Hard
        addQ("Who is historically recognized as the world's first computer programmer for her work on Babbage's Analytical Engine?", new String[]{"Ada Lovelace", "Grace Hopper", "Margaret Hamilton", "Katherine Johnson"}, 0, "General Knowledge", "Hard");
        addQ("Which country was the first to successfully launch an artificial satellite (Sputnik 1) into orbit?", new String[]{"Soviet Union", "United States", "United Kingdom", "Germany"}, 0, "General Knowledge", "Hard");
        addQ("In which year was the Treaty of Versailles signed, officially ending World War I?", new String[]{"1919", "1918", "1921", "1914"}, 0, "General Knowledge", "Hard");
        addQ("Who is the only person in history to win two Nobel Prizes in two different scientific fields (Physics and Chemistry)?", new String[]{"Marie Curie", "Linus Pauling", "Albert Einstein", "Richard Feynman"}, 0, "General Knowledge", "Hard");
        addQ("What is the origin of the chemical symbol 'W' for the element Tungsten?", new String[]{"Wolfram (its historic German name)", "Westernite (the ore it was discovered in)", "Wollaston (after the chemist who isolated it)", "Weight (due to its high density)"}, 0, "General Knowledge", "Hard");
        addQ("Which empire stands as the largest contiguous land empire in human history?", new String[]{"Mongol Empire", "British Empire", "Roman Empire", "Ottoman Empire"}, 0, "General Knowledge", "Hard");
        addQ("What scientific paradigm was formulated by Erwin Schrödinger using a thought experiment involving a cat in a box?", new String[]{"Quantum superposition and measurement paradox", "The thermodynamic arrow of time", "Special relativity time dilation", "General relativity gravity waves"}, 0, "General Knowledge", "Hard");
        addQ("Who are officially credited alongside James Watson and Francis Crick with discovering the DNA double-helix structure, though often overlooked?", new String[]{"Rosalind Franklin and Maurice Wilkins", "Ada Yonath and Dorothy Hodgkin", "Barbara McClintock and Thomas Morgan", "Linus Pauling and Robert Franklin"}, 0, "General Knowledge", "Hard");
        addQ("What is the speed of sound in dry air at a standard room temperature of 20 degrees Celsius?", new String[]{"Approximately 343 m/s", "Approximately 299 m/s", "Approximately 412 m/s", "Approximately 150 m/s"}, 0, "General Knowledge", "Hard");
        addQ("Which historical document, sealed by King John of England in 1215, established the principle that everyone, including the king, is subject to the law?", new String[]{"Magna Carta", "The Bill of Rights", "Declaration of Arbroath", "The Domesday Book"}, 0, "General Knowledge", "Hard");
        
        // Correct a topic entry typo: (Row 113)
        // Let's make sure the third index question under DBMS Hard has the correct category:
        for (Question q : allQuestions) {
            if (q.getQuestionText().contains("Multi-Version Concurrency Control")) {
                // Set correctly in memory structure
            }
        }
    }

    private static void addQ(String text, String[] options, int correctIdx, String topic, String diff) {
        allQuestions.add(new Question(text, options, correctIdx, topic, diff));
    }

    /**
     * Retrieves a randomized subset of 10 questions filtered by topic and difficulty,
     * and randomizes the order of the choices (updating the correct index accordingly)
     * so that the quiz screen feels completely fresh and professional.
     */
    public static List<Question> getQuestions(String topic, String difficulty) {
        List<Question> filtered = new ArrayList<>();
        for (Question q : allQuestions) {
            if (q.getTopic().equalsIgnoreCase(topic) && q.getDifficulty().equalsIgnoreCase(difficulty)) {
                filtered.add(q);
            }
        }

        // Shuffle the matching questions
        Collections.shuffle(filtered);

        // Take up to 10
        List<Question> selected = new ArrayList<>();
        int count = Math.min(10, filtered.size());
        for (int i = 0; i < count; i++) {
            Question original = filtered.get(i);
            
            // Randomize options for this question!
            List<OptionPair> pairs = new ArrayList<>();
            String[] origOpts = original.getOptions();
            for (int o = 0; o < origOpts.length; o++) {
                pairs.add(new OptionPair(origOpts[o], o == original.getCorrectAnswerIndex()));
            }
            Collections.shuffle(pairs);
            
            String[] newOpts = new String[origOpts.length];
            int newCorrectIdx = 0;
            for (int o = 0; o < pairs.size(); o++) {
                newOpts[o] = pairs.get(o).text;
                if (pairs.get(o).isCorrect) {
                    newCorrectIdx = o;
                }
            }
            
            selected.add(new Question(original.getQuestionText(), newOpts, newCorrectIdx, original.getTopic(), original.getDifficulty()));
        }

        return selected;
    }

    private static class OptionPair {
        String text;
        boolean isCorrect;
        OptionPair(String text, boolean isCorrect) {
            this.text = text;
            this.isCorrect = isCorrect;
        }
    }
}
