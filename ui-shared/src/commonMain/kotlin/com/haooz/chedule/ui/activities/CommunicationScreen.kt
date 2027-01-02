/** 问题反馈页面 - Screen */
package com.haooz.chedule.ui.activities

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import com.haooz.chedule.i18n.AboutStr
import com.haooz.chedule.i18n.L
import com.haooz.chedule.ui.components.pageTopExtra
import com.haooz.chedule.ui.utils.screenWidthDp
import com.haooz.nexioui.card.Card
import com.haooz.nexioui.scaffold.Scaffold
import com.haooz.nexioui.smalltitle.SmallTitle
import com.haooz.nexioui.topappbar.CollapsibleTopAppBarDefaults
import com.haooz.nexioui.topappbar.SharedScrollBehavior
import com.haooz.nexioui.topappbar.collapsibleTopInset
import com.haooz.nexioui.arrowpreference.ArrowPreference
import com.haooz.nexioui.scrollhaptic.scrollEndHaptic
import com.haooz.nexioui.scrolledge.scrollEdge

@Composable
fun CommunicationScreen(
    scrollBehavior: SharedScrollBehavior? = null,
    /** 应用内反馈：手机端进路由栈，平板端在右栏切 dest（所以用回调而不是直接拿 router） */
    onOpenFeedback: () -> Unit = {},
    /** 开发进度 */
    onOpenRoadmap: () -> Unit = {},
) {
    val isTablet = screenWidthDp() >= 600
    val tabletHorizontalPadding = if (isTablet) 20.dp else 16.dp

    Scaffold(
        topBar = {}
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            val listState = rememberLazyListState()
            val hapticFeedback = LocalHapticFeedback.current
            val uriHandler = LocalUriHandler.current
            val feedbackUrl =
                "https://github.com/BallTH24/NexioSchedule/issues"
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .scrollEdge(listState, scrollBehavior)
                    .scrollEndHaptic(hapticFeedbackType = HapticFeedbackType.TextHandleMove)
                    .collapsibleTopInset(scrollBehavior)
                    .then(
                        scrollBehavior?.let { Modifier.nestedScroll(it.nestedScrollConnection) }
                            ?: Modifier
                    ),
                contentPadding = PaddingValues(
                    start = tabletHorizontalPadding,
                    end = tabletHorizontalPadding,
                    top = paddingValues.calculateTopPadding() + CollapsibleTopAppBarDefaults.CollapsedHeight +
                        pageTopExtra(isTablet, hasSmallTitle = true),
                    bottom = 60.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // QQ group/channel hidden in Thailand & Global fork.
                item {
                    SmallTitle(
                        text = AboutStr.feedbackSuggestions(),
                    )
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        insideMargin = PaddingValues(0.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            ArrowPreference(
                                title = AboutStr.feedbackOnGitHub(),
                                summary = AboutStr.githubIssuesSummary(),
                                onClick = {
                                    hapticFeedback.performHapticFeedback(HapticFeedbackType.VirtualKey)
                                    uriHandler.openUri(feedbackUrl)
                                }
                            )
                            ArrowPreference(
                                title = AboutStr.feedbackForm(),
                                summary = AboutStr.feedbackFormSummary(),
                                onClick = {
                                    onOpenFeedback()
                                }
                            )
                            ArrowPreference(
                                title = L("开发者 Instagram", "Developer Instagram", "開發者 Instagram", "開發者 Instagram", "開発者 Instagram", th = "Instagram ผู้พัฒนา")(),
                                summary = "@ball_dev_ · instagram.com/ball_dev_",
                                onClick = {
                                    hapticFeedback.performHapticFeedback(HapticFeedbackType.VirtualKey)
                                    uriHandler.openUri("https://www.instagram.com/ball_dev_/")
                                }
                            )
                        }
                    }
                }
                item {
                    SmallTitle(
                        text = AboutStr.featureProgress(),
                    )
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        insideMargin = PaddingValues(0.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            ArrowPreference(
                                title = AboutStr.featureProgressTitle(),
                                summary = AboutStr.featureProgressSummary(),
                                onClick = {
                                    onOpenRoadmap()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
