import React from "react"
import { useLocation} from "react-router-dom"
// useLocation is a hook that gives you access to the current URL's location object, including state passed via navigation.

 const QuizResult = () => {
		const location = useLocation()
		const { quizQuestions, totalScores } = location.state
        /**
         *  - useLocation() returns the current location object.
            - location.state is expected to have quizQuestions (an array of questions) and totalScores (number of correct answers), 
              which were likely passed from the previous page using navigate() or Link.
            - This line destructures quizQuestions and totalScores from location.state.
         */

		const numQuestions = quizQuestions.length
		const percentage = Math.round((totalScores / numQuestions) * 100)

		const handleRetakeQuiz = () => {
			alert("Oops! this functionality was not implemented!!!")
		}

		return (
			<section className="container mt-5">
				<h3>Your Quiz Result Summary</h3>
				<hr />
				<h5 className="text-info">
					You answered {totalScores} out of {numQuestions} questions correctly.
				</h5>
				<p>Your total score is {percentage}%.</p>

				<button className="btn btn-primary btn-sm" onClick={handleRetakeQuiz}>
					Retake this quiz
				</button>
			</section>
		)
 }

 export default QuizResult