export interface Answer {
  answerID: string | null,
  questionID: string | null,
  answer: string,
  isCorrect: boolean,
  dateCreated: Date | null,
  dateEdited: Date | null
}
