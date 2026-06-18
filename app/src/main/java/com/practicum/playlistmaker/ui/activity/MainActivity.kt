package com.practicum.playlistmaker.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.practicum.playlistmaker.ui.navigation.PlaylistHost
import com.practicum.playlistmaker.ui.playlist.PlaylistsViewModel
import com.practicum.playlistmaker.ui.search.SearchViewModel
import com.practicum.playlistmaker.ui.theme.PlaylistMakerTheme
import com.practicum.playlistmaker.ui.theme.ThemeViewModel

class MainActivity : ComponentActivity() {
    private val searchViewModel by viewModels<SearchViewModel> {
        SearchViewModel.getViewModelFactory(applicationContext)
    }
    private val playlistsViewModel by viewModels<PlaylistsViewModel> {
        PlaylistsViewModel.factory(applicationContext)
    }
    private val themeViewModel by viewModels<ThemeViewModel> {
        ThemeViewModel.factory(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()
            PlaylistMakerTheme(darkTheme = isDarkTheme, dynamicColor = false) {
                PlaylistHost(
                    searchViewModel = searchViewModel,
                    playlistsViewModel = playlistsViewModel,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { themeViewModel.toggleTheme() },
                )
            }
        }
    }
}