object Demo {
  def main(args: Array[String]): Unit = {
    if (args.nonEmpty) {
      println("You passed these arguments:")
      for (arg <- args) {
        println(arg)
      }
    } else {
      println("No arguments passed")
    }
  }
}
