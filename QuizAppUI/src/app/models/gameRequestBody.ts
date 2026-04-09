import {QuestionRequestBody} from './quesitonRequestBody';

export interface GameRequestBody {
  title: string,
  publicGame: boolean,
  gameId: string | null,
  question: QuestionRequestBody[]
}
