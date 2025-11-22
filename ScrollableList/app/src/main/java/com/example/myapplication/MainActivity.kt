package com.example.myapplication

import Model.Team
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme



class Datasource() {
    fun loadTeams(): List<Team> {
        return listOf<Team>(
            Team(R.string.team1, R.drawable.image1),
            Team(R.string.team2, R.drawable.image2),
            Team(R.string.team3, R.drawable.image3),
            Team(R.string.team4, R.drawable.image4),
            Team(R.string.team5, R.drawable.image5),
            Team(R.string.team6, R.drawable.image6),
            Team(R.string.team7, R.drawable.image7),
            Team(R.string.team8, R.drawable.image8),
            Team(R.string.team9, R.drawable.image9),
            Team(R.string.team10, R.drawable.image10),
            Team(R.string.team11, R.drawable.image11),
            Team(R.string.team12, R.drawable.image12),
            Team(R.string.team13, R.drawable.image13),
            Team(R.string.team14, R.drawable.image14),
            Team(R.string.team15, R.drawable.image15),
            Team(R.string.team16, R.drawable.image16),
        )

    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TeamApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun TeamList (teamList: List<Team>, modifier: Modifier = Modifier){
    LazyColumn(modifier = modifier){
        items(teamList) { team ->
            TeamCard(
                team = team,
                modifier = Modifier.padding(8.dp)
            )
        }

    }
}

@Composable
fun TeamApp(modifier: Modifier = Modifier) {
    val layoutDirection = LocalLayoutDirection.current
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(
                start = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection),
                ),
    ) {
        TeamList(
            teamList = Datasource().loadTeams(),
        )
    }

}

@Composable
fun TeamCard(team: Team, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Image(
            painter = painterResource(team.imageResourceId),
            contentDescription = stringResource(team.stringResourceId),
            modifier = Modifier
                .fillMaxWidth()
                .height(194.dp),
            contentScale = ContentScale.Fit

        )
        Text(
            text = LocalContext.current.getString(team.stringResourceId),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.headlineSmall

        )
    }
}

@Preview
@Composable
fun TeamAppPreview(){
    MyApplicationTheme {
        TeamApp()
    }

}
