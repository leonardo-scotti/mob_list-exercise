package com.aulasandroid.list_exercise.repository

import com.aulasandroid.list_exercise.model.Game

fun getAllGames(): List<Game> {
    return listOf(
        Game(id = 1, tittle = "Resident Evil Village", studio = "Capcom", releaseYear = 2021),
        Game(id = 2, tittle = "The Last of Us Part II", studio = "Naughty Dog", releaseYear = 2020),
        Game(id = 4, tittle = "Elden Ring", studio = "FromSoftware", releaseYear = 2022),
        Game(id = 6, tittle = "God of War Ragnarök", studio = "Santa Monica Studio", releaseYear = 2022),
        Game(id = 8, tittle = "Marvel's Spider-Man 2", studio = "Insomniac Games", releaseYear = 2023),
        Game(id = 10, tittle = "Resident Evil 4 Remake", studio = "Capcom", releaseYear = 2023),
        Game(id = 3, tittle = "Uncharted 4: A Thief's End", studio = "Naughty Dog", releaseYear = 2016),
        Game(id = 5, tittle = "Sekiro: Shadows Die Twice", studio = "FromSoftware", releaseYear = 2019),
        Game(id = 7, tittle = "God of War", studio = "Santa Monica Studio", releaseYear = 2018),
        Game(id = 9, tittle = "Marvel's Spider-Man", studio = "Insomniac Games", releaseYear = 2018),
    )
}

fun getGamesByStudio(studio: String): List<Game> {
    return getAllGames().filter {
        game -> game.studio.startsWith(studio, ignoreCase = true)
    }
}