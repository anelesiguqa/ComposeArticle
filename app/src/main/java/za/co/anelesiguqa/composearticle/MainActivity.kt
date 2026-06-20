package za.co.anelesiguqa.composearticle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsEndWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import za.co.anelesiguqa.composearticle.ui.theme.ComposeArticleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeArticleTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ComposeTutorial(
                        title = stringResource(R.string.jetpack_compose_title),
                        intro = stringResource(R.string.intro_text),
                        body = stringResource(R.string.body_text)
                    )
                }
            }
        }
    }
}

@Composable
fun ComposeTutorial(title: String, intro: String, body: String,
                    modifier: Modifier = Modifier) {
    Column(modifier = Modifier) {
        val composeBackground = painterResource(R.drawable.bg_compose_background)
        Image(
            painter = composeBackground,
            contentDescription = null)
        Text(text = title,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(16.dp))
        Text(text = intro,
            textAlign = TextAlign.Justify,
            modifier = Modifier
                .padding(16.dp))
        Text(text = body,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeArticleTheme {
        ComposeTutorial(
            title = stringResource(R.string.jetpack_compose_title),
            intro = stringResource(R.string.intro_text),
            body = stringResource(R.string.body_text)
        )
    }
}