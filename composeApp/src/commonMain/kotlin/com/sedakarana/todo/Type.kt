package com.sedakarana.todo

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import org.jetbrains.compose.resources.Font
import todo.composeapp.generated.resources.MontserratBold
import todo.composeapp.generated.resources.MontserratMedium
import todo.composeapp.generated.resources.Res

@Composable
fun getRegularFont() = FontFamily(Font(Res.font.MontserratMedium))

@Composable
fun getBoldFonT() = FontFamily(Font(Res.font.MontserratBold))