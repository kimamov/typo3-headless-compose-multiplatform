package mir.app.headless.t3.util

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import mir.app.headless.platform.openUrl

object T3HtmlParser {
    private val anchorRegex = Regex(
        """<a\s+[^>]*href="([^"]*)"[^>]*>(.*?)</a>""",
        RegexOption.IGNORE_CASE,
    )

    @Composable
    fun HtmlText(
        html: String,
        onNavigate: (String) -> Unit,
        style: TextStyle = LocalTextStyle.current,
        baseUrl: String = "https://api.t3pwa.com",
    ) {
        val annotated = remember(html, onNavigate) { parseHtml(html, baseUrl, onNavigate) }
        Text(
            text = annotated,
            style = style,
        )
    }

    internal fun parseHtml(
        html: String,
        baseUrl: String,
        onNavigate: (String) -> Unit,
    ): AnnotatedString {
        val normalized = html
            .replace(Regex("""<br\s*/?>""", RegexOption.IGNORE_CASE), "\n")
            .replace(Regex("""</p>\s*<p>""", RegexOption.IGNORE_CASE), "\n\n")
            .replace(Regex("""<p>""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""</p>""", RegexOption.IGNORE_CASE), "\n")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&lt;", "<")
            .replace("&gt;", ">")

        return buildAnnotatedString {
            var lastIndex = 0
            anchorRegex.findAll(normalized).forEach { match ->
                val before = normalized.substring(lastIndex, match.range.first)
                append(stripTags(before))

                val href = match.groupValues[1]
                val linkText = stripTags(match.groupValues[2])
                val start = length
                append(linkText)
                addLink(
                    LinkAnnotation.Clickable(
                        tag = href,
                        styles = TextLinkStyles(
                            style = androidx.compose.ui.text.SpanStyle(
                                color = androidx.compose.ui.graphics.Color(0xFF1565C0),
                                textDecoration = TextDecoration.Underline,
                            ),
                        ),
                        linkInteractionListener = {
                            if (T3LinkUtils.isInternalCmsLink(href, baseUrl)) {
                                onNavigate(href)
                            } else {
                                openUrl(href)
                            }
                        },
                    ),
                    start = start,
                    end = length,
                )
                lastIndex = match.range.last + 1
            }
            append(stripTags(normalized.substring(lastIndex)))
        }
    }

    private fun stripTags(text: String): String {
        return text.replace(Regex("<[^>]+>"), "").trim()
    }
}
