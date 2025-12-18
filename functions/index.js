const {onRequest} = require("firebase-functions/v2/https");
const logger = require("firebase-functions/logger");
const admin = require("firebase-admin");

admin.initializeApp();

// Example backend function to log high scores or game events
exports.submitScore = onRequest((request, response) => {
  const score = request.query.score;
  const user = request.query.user || "Anonymous";

  if (!score) {
      response.status(400).send("Missing score parameter");
      return;
  }

  logger.info("Score submitted", {structuredData: true});

  // Here you would typically save to Firestore
  // admin.firestore().collection("scores").add({ user: user, score: parseInt(score), timestamp: admin.firestore.FieldValue.serverTimestamp() });

  response.send(`Score ${score} received for user ${user}!`);
});

// Example function related to the game theme
exports.checkSchrodingersBox = onRequest((request, response) => {
    const isAlive = Math.random() < 0.5;
    const result = isAlive ? "Alive" : "Dead";
    response.json({ catStatus: result, timestamp: new Date().toISOString() });
});
