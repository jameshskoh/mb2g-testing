package guru.springframework

class GroovyHelloWorld {
    String getGreeting() {
        return "Hello world"
    }

    static void main(String[] args) {
        println new GroovyHelloWorld().getGreeting()
        println new JavaHelloWorld().hello
    }
}
