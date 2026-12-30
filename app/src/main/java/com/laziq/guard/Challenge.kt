package com.laziq.guard

object Challenge {

    private val missions = listOf(
        "Do 10 push-ups. Take your time.",
        "Drink a glass of water and wash your face.",
        "Walk around outside for 5 minutes.",
        "Tidy your sleeping area for 5 minutes.",
        "Wash your dishes.",
        "Do 20 slow squats.",
        "Stretch your whole body for 3 minutes.",
        "Make your bed properly.",
        "Take a refreshing shower.",
        "Walk around your room for 5 minutes.",
        "Clean your shoes.",
        "Do 15 jumping jacks if comfortable.",
        "Put your phone down and breathe slowly for 2 minutes.",
        "Organise your clothes.",
        "Do 10 slow lunges.",
        "Step outside and get some fresh air.",
        "Sweep your room.",
        "Drink water and take 10 deep breaths.",
        "Do a 5-minute bodyweight workout.",
        "Sit quietly and focus on your breathing for 3 minutes."
    )

    private var previous = ""

    fun next(): String {
        val available = missions.filter { it != previous }
        val selected = available.random()
        previous = selected
        return selected
    }
}
