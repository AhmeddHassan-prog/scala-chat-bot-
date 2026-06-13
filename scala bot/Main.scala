// Main entry point for the Scala Programming Assistant
// CCS219 - Functional Programming
// Integrated with RecommendationEngine and MemoryTracker

import scala.annotation.tailrec
import scala.io.StdIn.readLine
import KnowledgeBase._
import RecommendationEngine._
import MemoryTracker._

object Main {

  def greetUser(): String =
    "Hi! I'm your Scala programming assistant.\n" +
    "Ask me about any Scala / FP topic (val, recursion, map, pattern matching, etc.)\n" +
    "Type 'list' to see all topics, 'help' for commands, or 'exit' to quit.\n"


  // splits input into lowercase words for keyword matching
  def parseInput(input: String): List[String] =
    input.toLowerCase.trim.split("\\s+").toList


  // routes the user input to the right response using pattern matching
  def handleUserInput(input: String): String = {
    val tokens = parseInput(input)

    tokens match {
      case Nil => "Please type something."

      case "exit" :: _ | "quit" :: _ | "bye" :: _ =>
        "Bye! Good luck with your Scala journey."

      case "hi" :: _ | "hello" :: _ | "hey" :: _ =>
        "Hey! What Scala topic do you want to learn about?"

      case "help" :: _ =>
        "Commands:\n" +
        "  list           - show all topics\n" +
        "  beginner       - show beginner topics\n" +
        "  intermediate   - show intermediate topics\n" +
        "  advanced       - show advanced topics\n" +
        "  exit           - quit\n" +
        "Or just ask about a topic (e.g. 'tell me about recursion')."

      case "list" :: _ => listAllTopics()

      case "beginner" :: _     => listByDifficulty("beginner")
      case "intermediate" :: _ => listByDifficulty("intermediate")
      case "advanced" :: _     => listByDifficulty("advanced")

      // default: try searching the knowledge base by keywords
      case _ => respondWithSearch(input)
    }
  }


  // formats one topic into a readable response
  def formatTopic(t: ScalaTopic): String =
    s"\n--- ${t.name} (${t.difficulty}) ---\n" +
    s"${t.description}\n\n" +
    s"Example:\n${t.example}\n"


  // searches the knowledge base and returns the top match (or fallback)
  def respondWithSearch(input: String): String = {
    val results = search(input)
    // BREAKPOINT: Set breakpoint here to debug search results
    // You can evaluate: input, results, results.headOption
    results match {
      case Nil =>
        "Hmm I dont know that one yet. Try 'list' to see what topics I cover."
      case top :: _ =>
        formatTopic(top)
    }
  }


  // lists all topics using foldLeft (HOF demo)
  def listAllTopics(): String =
    topics.foldLeft("Available topics:\n") { (acc, t) =>
      acc + s"  ${t.id}. ${t.name} (${t.difficulty})\n"
    }


  // lists topics filtered by difficulty (uses helper from KnowledgeBase)
  def listByDifficulty(level: String): String = {
    val filtered = byDifficulty(level)
    filtered match {
      case Nil => s"No $level topics yet."
      case xs  => xs.foldLeft(s"$level topics:\n") { (acc, t) =>
        acc + s"  ${t.id}. ${t.name}\n"
      }
    }
  }


  // Integrated tail recursive chat loop
  @tailrec
  def chatLoop(turn: Int, state: ConversationState, prefs: UserPreferences): Unit = {
    print(s"\n[$turn][Mood: ${getUserMood(state)}] you: ")
    val input = readLine()
    // BREAKPOINT: Set breakpoint here to debug input processing
    // You can evaluate: input, turn, state, prefs, tokens, etc.

    if (input == null || parseInput(input).exists(w => w == "exit" || w == "quit" || w == "bye")) {
        val summary = getMostDiscussedTopics(state)
        if (summary.nonEmpty) {
            println("bot: Bye! Most discussed words: " + summary.map(_._1).mkString(", "))
        } else {
            println("bot: Bye! Good luck with your Scala journey.")
        }
    } else {
      val tokens = parseInput(input)
      
      // 1. Check for repetition using memory
      if (detectRepeatedQuery(tokens, state)) {
        println("bot: You just asked that! Try something else.")
        chatLoop(turn + 1, state, prefs)
      } else {
        // 2. Search for the topic
        val searchResults = search(input)
        val searchResult = searchResults.headOption
        
        val response = searchResult match {
          case Some(topic) => formatTopic(topic)
          case None => handleUserInput(input)
        }
        
        println(s"bot: $response")

        // 3. Update Preferences & State
        val newPrefs = searchResult.map(t => updatePreferences(prefs, t.category)).getOrElse(prefs)
        val newState = logInteraction(state, tokens, response, searchResult)

        // 4. Occasionally offer a recommendation
        if (turn % 3 == 0) {
          val recs = recommend(newPrefs, topics)
          recs.headOption.foreach(r => println(s"Hint: ${explainRecommendation(r)}"))
        }

        chatLoop(turn + 1, newState, newPrefs)
      }
    }
  }


  def main(args: Array[String]): Unit = {
    // BREAKPOINT: Set breakpoint here to debug from start
    println(greetUser())
    chatLoop(1, ConversationState(), UserPreferences())
  }

}
