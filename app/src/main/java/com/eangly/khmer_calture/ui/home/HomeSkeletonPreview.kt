package com.eangly.khmer_calture.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.eangly.khmer_calture.ui.preview.PreviewSurface

@Preview(name = "Phone", showBackground = true, device = "spec:width=411dp,height=891dp")
@Preview(name = "Tablet", showBackground = true, device = "spec:width=1280dp,height=800dp,dpi=240")
@Composable
private fun HomeSkeletonPreview() = PreviewSurface {
    HomeSkeleton()
}
