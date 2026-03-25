import {QuestionRequestBody} from './quesitonRequestBody';

export interface GameRequestBody {
  title: string,
  publicGame: boolean,
  question: QuestionRequestBody[]
}
