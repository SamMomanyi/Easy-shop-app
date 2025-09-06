package com.example.easyshop.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.easyshop.R
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import coil.compose.AsyncImage
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic
import com.tbuonomo.viewpagerdotsindicator.compose.type.WormIndicatorType



@Composable
fun BannerView(modifier: Modifier) {
    var bannerList by remember {
        mutableStateOf<List<String>>(emptyList())
    }
    //we can have multiple images stored here then utilize them
    //images like events promotions and all that ads
    //we created a cloudinary account / folder for the images and a firestore collection for the data(URLS)
    //open firebase ->collections->add collection->create array ->of string value ->name urls -> copy and paste urls into each string value
    //we can then get the images same way we got the name
    LaunchedEffect(Unit) {
        Firebase.firestore.collection("data")
            .document("banners")
            .get().addOnCompleteListener() {
                //get the array and convert it to a
                bannerList = it.result.get("urls") as List<String>
            }

    }
    //test to get the images
    //Text(text = bannerList.toString())
    //we are using one async image so that the image is shown once but we will use a horizontal pager to swipe

    Column(
      //  modifier = modifier
    ) {
        val pagerState = rememberPagerState(0) {
            bannerList.size //we provide the count(number of items)
        }
        //we need to provide a state for HorizontalPager create state pagerState
        //we also need to provide dots to show which image has been clicked or currently selected //we need a dot librayr
        HorizontalPager(
            state = pagerState,
            pageSpacing = 24.dp //space between pages
        ) {
            AsyncImage(
                //it will show the current item for the current page
                model = bannerList.get(it),
                contentDescription = "banner",
                modifier = Modifier
                    .height(170.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        //google dots indicator type to see the different types
        if (bannerList.isNotEmpty()) {
            DotsIndicator(
                dotCount = bannerList.size,
                dotSpacing = 12.dp,
                type = WormIndicatorType(
                    DotGraphic(
                        color = MaterialTheme.colorScheme.primary,
                        size = 6.dp
                    )
                ),
                pagerState = pagerState, //it takes the pagerstate so it know which page we are in
                modifier = Modifier
                    .fillMaxWidth(),
            )
        }
    }

}
