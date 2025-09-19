package com.sedakarana.todo.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sedakarana.todo.colorWhite
import com.sedakarana.todo.data.entity.Task
import com.sedakarana.todo.getRegularFont
import com.sedakarana.todo.mainBackGround
import com.sedakarana.todo.row1
import com.sedakarana.todo.row2
import com.sedakarana.todo.row3
import com.sedakarana.todo.row4
import com.sedakarana.todo.ui.viewmodel.MainViewModel
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import todo.composeapp.generated.resources.Res
import todo.composeapp.generated.resources.check
import todo.composeapp.generated.resources.close
import todo.composeapp.generated.resources.delete
import todo.composeapp.generated.resources.search
import todo.composeapp.generated.resources.task
import todo.composeapp.generated.resources.uncheck
import kotlinx.serialization.encodeToString

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Main(
    navController: NavController,
    mainViewModel: MainViewModel = koinViewModel<MainViewModel>()
) {
    val taskList = mainViewModel.taskList.collectAsState()
    val searchStatus = remember { mutableStateOf(false) }
    val search = remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val colorsArray = arrayOf(row1, row2, row3, row4)

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(key1 = true) {
        mainViewModel.tasks()
    }

    Box(
        modifier = Modifier.fillMaxSize()
            .background(mainBackGround)
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        if (searchStatus.value) {
                            TextField(
                                value = search.value,
                                onValueChange = {
                                    search.value = it
                                    mainViewModel.search(it)
                                },
                                label = { Text(text = "Ara") },
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedLabelColor = Color.Transparent,
                                    unfocusedLabelColor = Color.Black,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                ),
                                modifier = Modifier
                                    .border(
                                        width = 1.dp,
                                        color = Color.Gray,
                                        shape = RoundedCornerShape(8.dp) // köşe yuvarlama
                                    )
                                    .fillMaxWidth()
                            )

                        } else {
                            Text(text = "Yapılacaklar")
                        }
                    },
                    actions = {
                        if (searchStatus.value) {
                            IconButton(onClick = {
                                searchStatus.value = false
                                search.value = ""
                            }) {
                                Icon(
                                    painter = painterResource(Res.drawable.close),
                                    contentDescription = "Close",
                                    modifier = Modifier.size(40.dp)

                                )
                            }
                        } else {
                            IconButton(onClick = {
                                searchStatus.value = true
                            }) {
                                Icon(
                                    painter = painterResource(Res.drawable.search),
                                    contentDescription = "Search",
                                    modifier = Modifier.size(40.dp)

                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = mainBackGround,
                        titleContentColor = Color.Black,
                        actionIconContentColor = Color.Black
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { navController.navigate("add") },
                    content = {
                        Icon(
                            painter = painterResource(Res.drawable.task),
                            contentDescription = "Task",
                            modifier = Modifier.size(40.dp)
                        )
                    }
                )
            },
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            }
        ) { paddingValues ->
            LazyColumn(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                items(
                    count = taskList.value.size,
                    itemContent = {
                        val task = taskList.value[it]
                        val randomColor = colorsArray.random()
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .height(80.dp)
                                .padding(10.dp)
                                .clickable(
                                    onClick = {
                                        val taskInfo = Json.encodeToString(task)
                                        navController.navigate("detail/$taskInfo")
                                    }
                                )
                                .background(randomColor, RoundedCornerShape(10.dp)),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween

                        ) {
                            Box(
                                modifier = Modifier.fillMaxHeight()
                                    .width(60.dp)
                                    .clickable(
                                        onClick = {
                                            var sendTask =
                                                Task(task.id, task.title, !task.isCompleted)
                                            mainViewModel.update(sendTask)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(if (task.isCompleted) Res.drawable.check else Res.drawable.uncheck),
                                    contentDescription = "",
                                    modifier = Modifier.size(30.dp),
                                    tint = Color.White
                                )
                            }
                            Box(
                                modifier = Modifier.fillMaxHeight()
                                    .weight(1f),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Text(
                                    modifier = Modifier.wrapContentSize(), text = task.title,
                                    textAlign = TextAlign.Start,
                                    fontSize = 15.sp,
                                    color = colorWhite,
                                    fontFamily = getRegularFont()
                                )
                            }
                            Box(
                                modifier = Modifier.fillMaxHeight()
                                    .width(60.dp)
                                    .clickable(
                                        onClick = {
                                            mainViewModel.delete(task.id)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(Res.drawable.delete),
                                    contentDescription = "",
                                    modifier = Modifier.size(30.dp),
                                    tint = Color.White
                                )
                            }

                        }
                    }
                )
            }

        }
    }


}