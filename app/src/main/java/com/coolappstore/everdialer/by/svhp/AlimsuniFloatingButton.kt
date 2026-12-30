package com.coolappstore.everdialer.by.svhp

import android.content.Intent
import androidx.compose.material3.Icon
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun AlimsuniFloatingButton(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    SmallFloatingActionButton(
        onClick = {
            context.startActivity(Intent(context, AlimsuniActivity::class.java))
        },
        modifier = modifier
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_cannabis_leaf),
            contentDescription = "Open virtual environment"
        )
    }
}
