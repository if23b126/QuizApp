import {Answer} from './answer';

export interface QuestionRequestBody {
  question: string,
  correctAnswer: Answer,
  wrongAnswer1: Answer,
  wrongAnswer2: Answer,
  wrongAnswer3: Answer,
  //image: Binary | null
}
