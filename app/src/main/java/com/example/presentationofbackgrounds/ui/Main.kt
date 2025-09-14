package com.example.presentationofbackgrounds.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.presentationofbackgrounds.backgrounds.Background
import com.example.presentationofbackgrounds.backgrounds.Backgrounds
import com.example.presentationofbackgrounds.data.BackgroundStore
import com.example.presentationofbackgrounds.viewmodels.ViewerViewModel

@SuppressLint("BuildListAdds")
@Composable
fun Main(
    viewModel: ViewerViewModel,
    toViewer: () -> Unit
) {
    val all = Backgrounds.all
    val context = LocalContext.current
    val store = remember { BackgroundStore(context) }
    val startPages by remember { mutableStateOf(viewModel.variants.value) }
    val selected by store.selectedBackground.collectAsState(initial = null)
    val variants by viewModel.variants.collectAsState()

    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            selected?.let { (bgId, index) ->
                Backgrounds.all
                    .firstOrNull { it.id == bgId }
                    ?.let { bg ->
                        bg.content(bg.variants.getOrNull(index) ?: bg.variants.first())
                    }
            }

            LazyVerticalGrid(
                columns = GridCells.Adaptive(336.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
            ) {
                itemsIndexed(all, key = { _, item -> item.id }) { index: Int, item: Background ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .padding(8.dp),
                        onClick = {
                            viewModel.setBackground(index)
                            toViewer()
                        }
                    ) {
                        Box {
                            item.content(item.variants[variants[index]])

                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    horizontalArrangement = Arrangement.Start,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color.DarkGray.copy(alpha = 0.55f))
                                            .padding(8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            stringResource(item.variants[variants[index]].name),
                                            color = Color.White,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            style = MaterialTheme.typography.titleLarge
                                        )
                                    }
                                }
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    horizontalArrangement = Arrangement.End,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color.DarkGray.copy(alpha = 0.5f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        HorizontalWheelPicker(
                                            modifier = Modifier.padding(8.dp),
                                            pages = item.variants.map { it.colorParams[0] },
                                            startPage = startPages[index],
                                            onPageSelected = {
                                                viewModel.setVariant(index, it)
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}