object NotificationFormatter {

  case class Email(to: String, subject: String)

  case class SMS(number: String, message: String)

  case class PushNotification(deviceId: String, message: String)

  trait Formatter[A] {
    def format(value: A): String
  }

  given emailFormatter: Formatter[Email] with {
    def format(value: Email): String =
      s"Email to ${value.to}: ${value.subject}"
  }

  given smsFormatter: Formatter[SMS] with {
    def format(value: SMS): String =
      s"SMS to ${value.number}: ${value.message}"
  }

  given pushNotificationFormatter: Formatter[PushNotification] with {
    def format(value: PushNotification): String =
      s"PUSH Notification to ${value.deviceId}: ${value.message}"
  }

  def display[A](value: A)(using formatter: Formatter[A]): Unit = {
    println(formatter.format(value))
  }


  def main(args: Array[String]): Unit = {
    display(SMS("4047621341", "Hey! Can we Talk"))

  }

}
