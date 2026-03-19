package com.example.p2_2

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.p2_2.ui.theme.P2_2Theme
import com.example.p2_2.ui.theme.darkcyan

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.v(TAG, "onCreate Called")
        Toast.makeText(this, "OnCreate Called", Toast.LENGTH_LONG).show()

        enableEdgeToEdge()
        setContent {
            P2_2Theme {
                val context = LocalContext.current

                var expanded by remember { mutableStateOf(false) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = { Text(stringResource(id = R.string.app_name)) },
                                actions = {
                                    IconButton(onClick = { sendEmail(context) }) {
                                        Icon(Icons.Default.Email, contentDescription = null)
                                    }
                                    IconButton(onClick = { openWeb(context) }) {
                                        Icon(Icons.Default.Public, contentDescription = null)
                                    }
                                    IconButton(onClick = { sendSMS(context) }) {
                                        Icon(Icons.Default.Send, contentDescription = null)
                                    }
                                    // DropdownMenu con estado recordado
                                    Box {
                                        IconButton(onClick = { expanded = true }) {
                                            Icon(Icons.Default.MoreVert, contentDescription = null)
                                        }
                                        DropdownMenu(
                                            expanded = expanded,
                                            onDismissRequest = { expanded = false }
                                        ) {
                                            DropdownMenuItem(
                                                text = { Text("Opción 1") },
                                                onClick = {
                                                    expanded = false
                                                }
                                            )
                                            DropdownMenuItem(
                                                text = { Text("Opción 2") },
                                                onClick = {
                                                    expanded = false
                                                }
                                            )
                                        }
                                    }
                                }
                            )
                        }
                    ) { innerPadding ->
                        PP(modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.v(TAG, "onStart"); Toast.makeText(this, "onStart", Toast.LENGTH_SHORT).show() }
    override fun onResume() { super.onResume(); Log.v(TAG, "onResume"); Toast.makeText(this, "onResume", Toast.LENGTH_SHORT).show() }
    override fun onPause() { super.onPause(); Log.v(TAG, "onPause"); Toast.makeText(this, "onPause", Toast.LENGTH_SHORT).show() }
    override fun onStop() { super.onStop(); Log.v(TAG, "onStop"); Toast.makeText(this, "onStop", Toast.LENGTH_SHORT).show() }
    override fun onDestroy() { super.onDestroy(); Log.v(TAG, "onDestroy"); Toast.makeText(this, "onDestroy", Toast.LENGTH_SHORT).show() }
}

private fun sendEmail(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:")
        putExtra(Intent.EXTRA_EMAIL, arrayOf("fernando.rc@aguascalientes.tecnm.mx"))
        putExtra(Intent.EXTRA_SUBJECT, "P2.2")
    }
    try { context.startActivity(intent) } catch (e: Exception) { }
}

private fun openWeb(context: Context) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
    try { context.startActivity(intent) } catch (e: Exception) { }
}

private fun sendSMS(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("smsto:")
        putExtra("sms_body", "Prueba SMS P2.2")
    }
    try { context.startActivity(intent) } catch (e: Exception) { }
}

@Composable
fun PP(modifier: Modifier = Modifier) {
    // Tu contador original con rememberSaveable
    var counter by rememberSaveable { mutableIntStateOf(0) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(darkcyan),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item {
            Image(
                painter = painterResource(id = R.drawable.mrs_graves),
                contentDescription = stringResource(id = R.string.descimg),
                modifier = Modifier.fillMaxWidth().height(350.dp).padding(32.dp)
            )

            Row(modifier = Modifier.padding(top = 8.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.ic_star),
                    contentDescription = "Like",
                    modifier = Modifier.clickable { counter++ }
                )
                Text(text = counter.toString(), color = Color.White, modifier = Modifier.padding(start = 4.dp))
            }
        }

        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                item { Image(painter = painterResource(id = R.drawable.cyn), contentDescription = stringResource(id = R.string.cyn), modifier = Modifier.size(250.dp, 350.dp).padding(10.dp)) }
                item { Image(painter = painterResource(id = R.drawable.entergun), contentDescription = stringResource(id = R.string.entergun), modifier = Modifier.size(250.dp, 350.dp).padding(10.dp)) }
                item { Image(painter = painterResource(id = R.drawable.fondolegal), contentDescription = stringResource(id = R.string.foleg), modifier = Modifier.size(250.dp, 350.dp).padding(10.dp)) }
                item { Image(painter = painterResource(id = R.drawable.amogos_logo), contentDescription = stringResource(id = R.string.amogos), modifier = Modifier.size(250.dp, 350.dp).padding(10.dp)) }
                item { Image(painter = painterResource(id = R.drawable.icon_splatoon), contentDescription = stringResource(id = R.string.icon_splat), modifier = Modifier.size(250.dp, 350.dp).padding(10.dp)) }
            }
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = stringResource(id = R.string.titulo), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp))
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = stringResource(id = R.string.nombre), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp))
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = stringResource(id = R.string.txt1), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp))
        }

        item {
            Text(text = stringResource(id = R.string.txt2), color = Color.LightGray, fontSize = 18.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp))
        }
    }
}