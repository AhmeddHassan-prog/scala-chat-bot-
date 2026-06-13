// MemoryTracker.scala
import KnowledgeBase._

object MemoryTracker {

  case class InteractionEntry(input: List[String], response: String, timestamp: Long)
  
  case class ConversationState(
    history: List[InteractionEntry] = Nil,
    lastTopic: Option[ScalaTopic] = None
  )

  // Pure function: Logs interaction and returns a NEW state
  def logInteraction(state: ConversationState, input: List[String], response: String, topic: Option[ScalaTopic]): ConversationState = {
    val entry = InteractionEntry(input, response, System.currentTimeMillis())
    state.copy(
      history = entry :: state.history, // Prepending is O(1) for Scala Lists
      lastTopic = topic.orElse(state.lastTopic)
    )
  }

  def getConversationHistory(state: ConversationState): List[InteractionEntry] =
    state.history.reverse // reverse for chronological order

  def getLastNInteractions(state: ConversationState, n: Int): List[InteractionEntry] =
    state.history.take(n)

  def getMostDiscussedTopics(state: ConversationState): List[(String, Int)] = {
    state.history
      .flatMap(_.input) // Flatten all words ever typed
      .groupBy(identity)
      .map { case (word, occurrences) => (word, occurrences.size) }
      .toList
      .sortBy(-_._2)
      .take(5)
  }

  // Uses pattern matching to detect if the user is repeating themselves
  def detectRepeatedQuery(input: List[String], state: ConversationState): Boolean = {
    state.history.headOption match {
      case Some(last) if last.input == input => true
      case _ => false
    }
  }

  def getUserMood(state: ConversationState): String = {
    val positiveWords = Set("great", "thanks", "cool", "wow", "awesome", "love", "happy")
    val negativeWords = Set("boring", "hate", "bad", "sad", "annoying")

    val allWords = state.history.flatMap(_.input).map(_.toLowerCase)
    val posCount = allWords.count(positiveWords.contains)
    val negCount = allWords.count(negativeWords.contains)

    if (posCount > negCount && posCount > 2) "Happy/Engaged"
    else if (negCount > posCount && negCount > 1) "Frustrated/Unhappy"
    else "Neutral/Curious"
  }

  // Conversation summary
  def summarizeConversation(state: ConversationState): String = {
    val topics = getMostDiscussedTopics(state).map(_._1).mkString(", ")
    s"So far, we’ve discussed ${state.history.size} interactions. Main topics: $topics."
  }
}
