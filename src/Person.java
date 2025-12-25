public class Person {
    public class Person implements Runnable{
        private String name;

        public String getName() {
            return name;
        }

        public Person(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            System.out.println("Person is running");
        }
/*
    @Override
    public void eat() {

    }

    @Override
    public void srat() {

    }

    @Override
    public void drink() {

    }

    @Override
    public void smoking() {

    }

    @Override
    public void ehatNaGalery() {

    }*/
    }

}
