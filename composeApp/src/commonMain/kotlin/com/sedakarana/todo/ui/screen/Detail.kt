package com.sedakarana.todo.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sedakarana.todo.colorBlack
import com.sedakarana.todo.data.entity.Task
import com.sedakarana.todo.getBoldFonT
import com.sedakarana.todo.mainBackGround
import com.sedakarana.todo.ui.viewmodel.DetailViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import todo.composeapp.generated.resources.Res
import todo.composeapp.generated.resources.back

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Detail(
    navController: NavController,
    task: Task,
    detailViewModel: DetailViewModel = koinViewModel<DetailViewModel>()
) {

    var title = remember { mutableStateOf("") }
    var closeStatus = detailViewModel.closeStatus.collectAsState()
    if (closeStatus.value) {
        navController.popBackStack()
    }
    LaunchedEffect(key1 = true) {
        title.value = task.title
    }
    Box(
        modifier = Modifier.fillMaxSize()
            .background(mainBackGround)
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text(text = "Yapılacak Güncelleme") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                painter = painterResource(Res.drawable.back),
                                contentDescription = ""
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = mainBackGround,
                        titleContentColor = Color.Black,
                        actionIconContentColor = Color.Black
                    )
                )
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier.fillMaxSize()
                    .padding(paddingValues),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "İşlemi Güncelleyiniz",
                    modifier = Modifier.padding(
                        top = 50.dp,
                        bottom = 50.dp,
                        start = 20.dp,
                        end = 20.dp
                    ),
                    fontFamily = getBoldFonT(),
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    color = colorBlack
                )
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    TextField(
                        value = title.value, onValueChange = {
                            title.value = it
                        },
                        modifier = Modifier.fillMaxWidth()
                            .padding(10.dp),
                        label = { Text(text = "Yapılacak İş") }
                    )
                }



                Button(
                    onClick = {
                        detailViewModel.update(task.id, title.value, task.isCompleted)
                    },
                    modifier = Modifier.padding(50.dp)
                ) {
                    Text(
                        text = "Güncelle",
                        fontFamily = getBoldFonT(),
                    )
                }

            }

        }
    }


}