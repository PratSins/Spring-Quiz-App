import React from "react"

const AnswerOptions = ({ question, isChecked, handleAnswerChange, handleCheckboxChange }) => {
	if (!question) {
		return (
			<div>
				No questions available, <br /> you may try agian by reducing your requested number of
				questions on this topic
			</div>
		)
	}

	const { id, questionType, choices } = question
	// Normalize choices: API may return an array, a comma-separated string, or undefined
	let choiceList = []
	if (Array.isArray(choices)) {
		choiceList = choices
	} else if (typeof choices === "string") {
		// Split comma-separated choices and trim whitespace
		choiceList = choices.split(",").map((c) => c.trim()).filter(Boolean)
	} else {
		choiceList = []
	}

	console.log("Rendering AnswerOptions for question id:", id, "choices:", choiceList)

	const renderOptions = () => {
		if (!choiceList.length) return <p>No available choices for this question.</p>

		// sort safely (strings) and render
		return choiceList
			.slice()
			.sort()
			.map((choice) => (
				<div key={choice} className="form-check mb-3">
					{questionType === "single" ? (
						<>
							<input
								className="form-check-input"
								type="radio"
								id={choice}
								name={id}
								value={choice}
								checked={isChecked(id, choice)}
								onChange={() => handleAnswerChange(id, choice)}
							/>
							<label htmlFor={choice} className="form-check-label ms-2">
								{choice}
							</label>
						</>
					) : (
						<>
							<input
								className="form-check-input"
								type="checkbox"
								id={choice}
								name={id}
								value={choice}
								checked={isChecked(id, choice)}
								onChange={() => handleCheckboxChange(id, choice)}
							/>
							<label htmlFor={choice} className="form-check-label ms-2">
								{choice}
							</label>
						</>
					)}
				</div>
			))
	}

	return <div>{renderOptions()}</div>
}

export default AnswerOptions