package br.com.hwbrasilhub

import androidx.compose.ui.window.ComposeUIViewController

private val store = IosStore()

@Suppress("unused", "FunctionName") // Chamado pelo Swift em ContentView.swift
fun MainViewController() = ComposeUIViewController { App(store) }
