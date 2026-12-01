object TypeClass {


 case class Dog(name:String)
 case class Cat(name:String)


 trait Animal[A] {
   def makeSound(animal:A):String
 }

 given dogObject:Animal[Dog] with {
   def makeSound(dog:Dog):String =
     s"${dog.name} says woof"
 }

  given Animal[Cat] with {
    def makeSound(cat: Cat): String =
      s"${cat.name} says meow"
  }

  given Animal[String] with {
    def makeSound(aniString: String): String =
      s"${aniString} says Hi"
  }

  def speak[A] (animal:A)(using instance:Animal[A]):String =
    instance.makeSound(animal)


  println(speak("Srinath"))

  def main(args: Array[String]): Unit = {

  }

}
