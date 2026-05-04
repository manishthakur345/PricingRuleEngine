bash
javac -d out $(find src -name '*.java') && java -cp out org.example.App
Step by step:

bash
# 1. Clean output dir
rm -rf out && mkdir out

# 2. Compile all .java files into ./out
javac -d out $(find src -name '*.java')

# 3. Run the main class
java -cp out org.example.App
Requirements: JDK 17+ (uses record). Check with java -version and javac -version.


Open/Closed: new payment policy = new PaymentRule class + register it. Zero edits to existing rules or resolver.
