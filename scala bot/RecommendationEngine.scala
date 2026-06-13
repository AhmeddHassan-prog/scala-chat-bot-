// RecommendationEngine.scala
import KnowledgeBase._

object RecommendationEngine {

  // Immutable state for user interests (topic category -> weight/score)
  case class UserPreferences(interests: Map[String, Int] = Map.empty)

  // Pure function: Returns a new preferences object with an incremented weight for a category
  def updatePreferences(prefs: UserPreferences, category: String): UserPreferences = {
    val currentWeight = prefs.interests.getOrElse(category, 0)
    prefs.copy(interests = prefs.interests + (category -> (currentWeight + 1)))
  }

  // Pure function: Recommends topics based on weight and difficulty
  def recommend(prefs: UserPreferences, allTopics: List[ScalaTopic]): List[ScalaTopic] = {
    allTopics
      .filterNot(t => prefs.interests.contains(t.category) && prefs.interests(t.category) > 5) // Skip "mastered"
      .sortBy { t =>
        val weight = prefs.interests.getOrElse(t.category, 0)
        // Sort by weight descending, then by ID to keep order stable
        (-weight, t.id)
      }
      .take(3)
  }

  // Friendly explanation for recommendations
  def explainRecommendation(item: ScalaTopic): String = {
    s"Based on your interest in ${item.category}, you might like: ${item.name}."
  }

  // Helper: Generate full recommendation response
  def recommendWithExplanation(prefs: UserPreferences, allTopics: List[ScalaTopic]): String = {
    val recs = recommend(prefs, allTopics)
    if (recs.isEmpty) "I couldn’t find a good match right now. Try exploring a new topic!"
    else recs.map(explainRecommendation).mkString("\n")
  }
}
