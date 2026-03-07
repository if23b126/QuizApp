CREATE SCHEMA IF NOT EXISTS quizapp;

CREATE TABLE IF NOT EXISTS quizapp.Answer (
    answerID UUID,
    questionID UUID,
    answer VARCHAR(255),
    isCorrect BOOLEAN,
    dateCreated TIMESTAMP,
    dateEdited TIMESTAMP,
    PRIMARY KEY (answerID)
);

CREATE TABLE IF NOT EXISTS quizapp.Question (
    questionID UUID,
    answerID UUID,
    question VARCHAR(255),
    dateCreated TIMESTAMP,
    dateEdited TIMESTAMP,
    PRIMARY KEY (questionID)
);

CREATE TABLE IF NOT EXISTS quizapp.GameQuestion (
    gameQuestionID UUID,
    gameID UUID,
    questionID UUID,
    orderIndex int,
    dateCreated TIMESTAMP,
    dateEdited TIMESTAMP,
    PRIMARY KEY (gameQuestionID)
);

CREATE TABLE IF NOT EXISTS quizapp.Game (
    gameID UUID,
    gameQuestionID UUID,
    userID UUID,
    dateCreated TIMESTAMP,
    dateEdited TIMESTAMP,
    PRIMARY KEY (gameID)
);

CREATE TABLE IF NOT EXISTS quizapp.User (
     userID UUID,
     username VARCHAR(255),
     password VARCHAR(255),
     dateCreated TIMESTAMP,
     dateEdited TIMESTAMP,
     PRIMARY KEY (userID)
);

ALTER TABLE ONLY quizapp.Answer ADD CONSTRAINT fk_questionID FOREIGN KEY (questionID) REFERENCES quizapp.Question(questionID);

ALTER TABLE ONLY quizapp.Question ADD CONSTRAINT fk_answerID FOREIGN KEY (answerID) REFERENCES quizapp.Answer(answerID);

ALTER TABLE ONLY quizapp.GameQuestion ADD CONSTRAINT fk_gameID FOREIGN KEY (gameID) REFERENCES quizapp.Game(gameID);
ALTER TABLE ONLY quizapp.GameQuestion ADD CONSTRAINT fk_questionID FOREIGN KEY (questionID) REFERENCES quizapp.Question(questionID);

ALTER TABLE ONLY quizapp.Game ADD CONSTRAINT fk_gameQuestionID FOREIGN KEY (gameQuestionID) REFERENCES quizapp.GameQuestion(gameQuestionID);
ALTER TABLE ONLY quizapp.Game ADD CONSTRAINT fk_userID FOREIGN KEY (userID) REFERENCES quizapp.User(userID);