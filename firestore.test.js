const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE = "alice_uid_01";
const BOB = "bob_uid_02";
const [host, portStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: { rules, host, port: parseInt(portStr, 10) },
  });
});

after(async () => {
  if (testEnv) await testEnv.cleanup();
});

beforeEach(async () => {
  if (testEnv) await testEnv.clearFirestore();
});

function baseProfile(overrides = {}) {
  const now = new Date(Date.now() - 2000);
  return {
    displayName: "Aiko Learner",
    jlptLevel: "N5",
    uiLanguage: "en",
    explanationLanguage: "en",
    themeMode: "SYSTEM",
    accentHex: "#FF6500",
    navPosition: "BOTTOM",
    startDestination: "dashboard",
    continueLastPage: true,
    lastRoute: "dashboard",
    dailyNewVocab: 15,
    dailyReviews: 60,
    dailyNewKanji: 5,
    sessionMinutes: 20,
    showRomaji: true,
    showFurigana: true,
    fontScale: 1.0,
    reducedMotion: false,
    streakDays: 3,
    longestStreak: 7,
    lastStudyDate: "2026-12-21",
    onboardingDone: true,
    createdAt: now,
    updatedAt: now,
    ...overrides,
  };
}

test("Unauthenticated users are denied all access", async () => {
  const db = testEnv.unauthenticatedContext().firestore();
  await assertFails(db.collection("users").doc(ALICE).get());
  await assertFails(db.collection("users").doc(ALICE).set(baseProfile()));
  await assertFails(db.collection("users").doc(ALICE).collection("vocabProgress").get());
});

test("Owner can create, read, and partially update profile; cross-user denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE).firestore();
  const bobDb = testEnv.authenticatedContext(BOB).firestore();

  await assertSucceeds(aliceDb.collection("users").doc(ALICE).set(baseProfile()));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE).get());
  await assertFails(bobDb.collection("users").doc(ALICE).get());

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).update({
      jlptLevel: "N4",
      accentHex: "#3949AB",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject ghost field & future timestamp & mutated createdAt
  await assertFails(
    aliceDb.collection("users").doc(ALICE).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE).update({
      updatedAt: new Date(Date.now() + 60000),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE).update({
      createdAt: new Date(Date.now() - 100),
      updatedAt: new Date(Date.now() - 100),
    })
  );
});

test("Owner vocabProgress CRUD mirrors Kotlin payload and rejects invalid state", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE).firestore();
  const bobDb = testEnv.authenticatedContext(BOB).firestore();
  const now = new Date(Date.now() - 2000);
  const payload = {
    entryId: "v_n5_001",
    status: "LEARNING",
    difficulty: 5.0,
    stability: 1.5,
    intervalDays: 1,
    easeFactor: 2.5,
    reps: 1,
    lapses: 0,
    dueAtMillis: Date.now() + 86400000,
    lastReviewAtMillis: Date.now() - 2000,
    favorite: true,
    known: false,
    note: "Remember pitch accent",
    updatedAtMillis: Date.now() - 2000,
    createdAt: now,
    updatedAt: now,
  };

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).collection("vocabProgress").doc("v_n5_001").set(payload)
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).collection("vocabProgress").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE).collection("vocabProgress").doc("v_n5_001").get()
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE).collection("vocabProgress").doc("v_n5_002").set({
      ...payload,
      entryId: "v_n5_002",
      id: "v_n5_002", // @DocumentId forbidden inside document body
    })
  );
});

test("Quiz records are immutable after create and customLists enforce bounds", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE).firestore();
  const now = new Date(Date.now() - 2000);
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).collection("quizHistory").doc("q_001").set({
      mode: "VOCAB",
      jlptLevel: "N5",
      score: 8,
      total: 10,
      accuracy: 80.0,
      weakIds: ["v_n5_002"],
      durationSeconds: 95,
      completedAtMillis: Date.now() - 2000,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE).collection("quizHistory").doc("q_001").update({
      score: 10,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).collection("customLists").doc("list_1").set({
      title: "Travel Essentials",
      description: "Key words for Tokyo trip",
      category: "VOCAB",
      itemIds: ["v_n5_001", "v_n5_003"],
      updatedAtMillis: Date.now() - 2000,
      createdAt: now,
      updatedAt: now,
    })
  );
});

test("readingDisplayMode and 5-status grammarProgress validate enums", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).set(
      baseProfile({ readingDisplayMode: "FURIGANA_ONLY", showFurigana: true, showRomaji: false })
    )
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).update({
      readingDisplayMode: "BOTH",
      showFurigana: true,
      showRomaji: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE).update({
      readingDisplayMode: "INVALID_MODE",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).collection("grammarProgress").doc("g_n5_001").set({
      entryId: "g_n5_001",
      completed: false,
      masteryPercent: 55,
      favorite: true,
      note: "Practice SOV order",
      status: "PRACTICING",
      known: false,
      updatedAtMillis: Date.now() - 2000,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE).collection("grammarProgress").doc("g_n5_001").update({
      status: "MASTERED",
      completed: true,
      known: true,
      masteryPercent: 100,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE).collection("grammarProgress").doc("g_n5_001").update({
      status: "BOGUS",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

