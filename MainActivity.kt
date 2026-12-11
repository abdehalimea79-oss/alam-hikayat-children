package com.example.alamhikayat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection

data class Story(val id: Int, val title: String, val category: String,
    val summary: String, val body: String, val emoji: String)

private val stories = listOf(
    Story(1, "الأرنب الذي تعلّم المشاركة", "قصص تربوية",
        "أرنب صغير يكتشف أن مشاركة أصدقائه تجعل اللعب أجمل.",
        """في غابة خضراء جميلة، عاش أرنب صغير اسمه بندق. كان يحب الجزر كثيراً ويجمعه في سلة قرب بيته.
في يوم مشمس، جاء أصدقاؤه: السلحفاة توتة والعصفور زقزوق. قالوا: «هل نلعب معاً؟» لكن بندق أخفى سلته وقال: «هذا الجزر لي وحدي!»
جلس الأصدقاء حزينين. وبعد قليل حاول بندق حمل السلة وحده، فسقطت حبات الجزر وتدحرجت في كل مكان.
أسرع أصدقاؤه لمساعدته. جمعت توتة الجزر، وطارت زقزوق لتلتقط الحبات البعيدة. قال بندق: «شكراً لكم. هل تتقاسمون الجزر معي؟»
ابتسم الجميع وصنعوا وليمة صغيرة. اكتشف بندق أن الفرح يكبر عندما نتشاركه.
ومنذ ذلك اليوم صار بندق أول من يدعو أصدقاءه إلى اللعب والطعام.""", "🐰"),
    Story(2, "القطة لولو والجرس الضائع", "مغامرات",
        "قطة فضولية تساعد جارتها في العثور على جرسها الصغير.",
        """كانت لولو قطة مرحة تحب استكشاف الحديقة. ذات صباح سمعت جارتها تقول: «لقد ضاع جرسي الصغير!»
قررت لولو أن تساعدها. بحثت تحت المقعد وخلف الأصيص وبين الزهور. ثم سمعت رنيناً خفيفاً قرب شجرة الليمون.
وجدت الجرس عالقاً في غصن منخفض. قفزت لولو برفق وأسقطته على العشب.
فرحت الجارة وقالت: «يا لك من قطة لطيفة!». عرفت لولو أن أجمل المغامرات هي التي نساعد فيها الآخرين.""", "🐱"),
    Story(3, "الدب فلفول ويوم المطر", "مضحكة",
        "دب صغير يحاول الخروج في المطر بطريقة طريفة.",
        """استيقظ الدب فلفول ووجد المطر ينقر نافذته: طق طق طق! أراد زيارة صديقه القنفذ، فارتدى معطفه الأصفر وحذاءه الكبير.
خرج إلى الطريق، لكنه نسي المظلة. عاد وأخذ مظلة كبيرة جداً، أكبر من باب البيت!
حاول فتحها، فارتفعت مع الريح وسحبته خطوات إلى الأمام. صاح فلفول: «أنا أطير من دون أجنحة!»
ساعده القنفذ على إغلاق المظلة. ثم جلسا يشربان الحليب الدافئ ويستمعان إلى المطر.
قال فلفول: «في المرة القادمة سأحضر مظلة بحجم رأسي فقط!» وضحكا معاً.""", "🐻"),
    Story(4, "نجمة لا تخاف الظلام", "قبل النوم",
        "نجمة صغيرة تتعلم أن الليل مكان هادئ وجميل.",
        """في السماء البعيدة عاشت نجمة صغيرة اسمها لمعة. كانت تحب النهار، لكنها تخاف عندما يحل الليل.
قال لها القمر: «لا تخافي يا لمعة، فالليل وقت الراحة والأحلام الجميلة».
نظرت لمعة إلى الأرض، فرأت طفلاً ينام، وأماً تغطي صغيرها، وعصفوراً يستريح في عشه.
أضاءت لمعة بلطف، وفهمت أن الليل ليس مخيفاً، بل يحمل السكينة والراحة.
ومنذ ذلك المساء صارت تحب وقت النوم وتحلم بحديقة من الغيوم والزهور.""", "⭐"),
    Story(5, "سلحفاة توتة والسباق العجيب", "مغامرات",
        "سباق طريف يعلّم أن لكل واحد منا قدراته.",
        """أعلنت حيوانات الغابة عن سباق إلى البحيرة. شارك الأرنب بندق والغزال سريع والسلحفاة توتة.
ضحك الأرنب وقال: «كيف ستسبقيننا؟» ابتسمت توتة وقالت: «سأحاول فقط».
انطلق الجميع. وصل الغزال إلى منعطف الطريق لكنه اختار ممراً طويلاً، أما الأرنب فتوقف ليلعب بالفراشات.
تابعت توتة السير بهدوء وسألت بومة حكيمة عن أقصر طريق آمن. وصلت إلى البحيرة وهي تبتسم.
قالت البومة: «السرعة جميلة، لكن الصبر والتفكير مهمان أيضاً». واتفق الجميع أن يكون السباق القادم سباق تعاون.""", "🐢"),
    Story(6, "العصفور الذي قال الحقيقة", "قصص تربوية",
        "عصفور صغير يتعلم أن الصدق يحتاج إلى شجاعة.",
        """كان زقزوق يلعب قرب عش أمه، فاصطدمت كرته بإناء صغير فسقط وانكسر.
خاف زقزوق واختبأ خلف الشجرة. عندما عادت أمه سألته: «هل تعرف ماذا حدث؟»
تردد قليلاً، ثم قال: «أنا آسف يا أمي، اصطدمت كرتي بالإناء».
احتضنته أمه وقالت: «شكراً لأنك قلت الحقيقة. سننظف المكان معاً، وفي المرة القادمة نلعب بعيداً عن الأواني».
شعر زقزوق بالراحة. عرف أن الاعتراف بالخطأ أفضل من إخفائه.""", "🐦")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StoryApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryApp() {
    var selected by remember { mutableStateOf<Story?>(null) }
    var category by remember { mutableStateOf("الكل") }
    var favorites by remember { mutableStateOf(setOf<Int>()) }
    val categories = listOf("الكل", "مضحكة", "مغامرات", "قبل النوم", "قصص تربوية")
    val visibleStories = stories.filter { category == "الكل" || it.category == category }

    MaterialTheme(colorScheme = lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF6750A4),
        secondary = androidx.compose.ui.graphics.Color(0xFFFFB74D),
        background = androidx.compose.ui.graphics.Color(0xFFFFFBF5))) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Scaffold(topBar = {
                TopAppBar(
                    title = { Text(if (selected == null) "🌈 عالم حكايات الأطفال" else selected!!.title,
                        fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        if (selected != null) IconButton(onClick = { selected = null }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "رجوع")
                        }
                    })
            }) { padding ->
                if (selected == null) {
                    Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
                        Text("أهلاً بك في عالم مليء بالخيال والمرح!",
                            fontSize = 20.sp, fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 12.dp))
                        Text("اختر حكايتك المفضلة اليوم ✨")
                        Spacer(Modifier.height(14.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(categories) { item ->
                                FilterChip(selected = category == item, onClick = { category = item },
                                    label = { Text(item) })
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(visibleStories) { story ->
                                StoryCard(story, favorites.contains(story.id),
                                    onOpen = { selected = story },
                                    onFavorite = {
                                        favorites = if (favorites.contains(story.id))
                                            favorites - story.id else favorites + story.id
                                    })
                            }
                            item { Text("المزيد من الحكايات قريباً 💜",
                                modifier = Modifier.fillMaxWidth().padding(20.dp),
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.primary) }
                        }
                    }
                } else {
                    StoryReader(selected!!, favorites.contains(selected!!.id), {
                        favorites = if (favorites.contains(selected!!.id))
                            favorites - selected!!.id else favorites + selected!!.id
                    }, Modifier.padding(padding))
                }
            }
        }
    }
}

@Composable
fun StoryCard(story: Story, favorite: Boolean, onOpen: () -> Unit, onFavorite: () -> Unit) {
    Card(shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth().clickable { onOpen() }) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(story.emoji, fontSize = 38.sp)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(story.title, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(story.category, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(5.dp))
                Text(story.summary, fontSize = 13.sp, maxLines = 2)
            }
            IconButton(onClick = onFavorite) {
                Icon(if (favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "المفضلة",
                    tint = if (favorite) androidx.compose.ui.graphics.Color.Red
                    else MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun StoryReader(story: Story, favorite: Boolean, onFavorite: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(18.dp)) {
        Text(story.emoji, fontSize = 54.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(Modifier.height(12.dp))
        Text(story.title, fontSize = 24.sp, fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        Text(story.category, color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(8.dp))
        OutlinedButton(onClick = onFavorite, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Icon(if (favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(if (favorite) "إزالة من المفضلة" else "أضف إلى المفضلة")
        }
        Spacer(Modifier.height(12.dp))
        LazyColumn {
            item {
                Text(story.body, fontSize = 19.sp, lineHeight = 34.sp,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 30.dp))
            }
        }
    }
}
