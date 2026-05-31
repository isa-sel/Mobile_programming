package com.example.assignment1.model.repository.poll

import com.example.assignment1.model.FirestorePoll
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirestorePollRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : FirestorePollRepository {

    private val pollsCollection = firestore.collection("polls")

    override fun getPolls(userId: String): Flow<List<FirestorePoll>> = callbackFlow {
        val listener = pollsCollection
            .whereEqualTo("userId", userId)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val polls = snapshot?.documents?.mapNotNull { doc ->
                    FirestorePoll(
                        id = doc.id,
                        userId = doc.getString("userId") ?: "",
                        question = doc.getString("question") ?: "",
                        createdAt = doc.getLong("createdAt") ?: 0L
                    )
                } ?: emptyList()
                trySend(polls)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addPoll(userId: String, question: String) {
        val data = hashMapOf(
            "userId" to userId,
            "question" to question,
            "createdAt" to System.currentTimeMillis()
        )
        pollsCollection.add(data).await()
    }

    override suspend fun deletePoll(pollId: String) {
        pollsCollection.document(pollId).delete().await()
    }
}